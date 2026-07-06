(function () {
  'use strict';

  const round = (value, decimals = 2) => {
    const factor = Math.pow(10, decimals);
    return Math.round((Number.isFinite(value) ? value : 0) * factor) / factor;
  };
  const toNumber = value => Number.isFinite(Number(value)) ? Number(value) : 0;
  const normalize = value => String(value || '').toLowerCase().normalize('NFD').replace(/[\u0300-\u036f]/g, '');

  function capitalizationPeriods(value) {
    const key = normalize(value);
    if (key.includes('diaria')) return 360;
    if (key.includes('quincenal')) return 24;
    if (key.includes('mensual')) return 12;
    if (key.includes('bimestral')) return 6;
    if (key.includes('trimestral')) return 4;
    if (key.includes('cuatrimestral')) return 3;
    if (key.includes('semestral')) return 2;
    if (key.includes('anual')) return 1;
    return 12;
  }

  function monthlyRate(input) {
    const tasa = Math.max(0, toNumber(input.tasaAnual)) / 100;
    const tipo = normalize(input.tipoTasa);
    if (tipo.includes('efectiva') || tipo.includes('tea')) {
      return Math.pow(1 + tasa, 1 / 12) - 1;
    }
    const m = capitalizationPeriods(input.frecuenciaCapitalizacion);
    return Math.pow(1 + tasa / m, m / 12) - 1;
  }

  function paidAtStart(input) {
    return normalize(input.tratamientoGastosIniciales).includes('pagados');
  }

  function baseData(input) {
    const c = { ...input };
    const valorVehiculo = Math.max(0, toNumber(c.valorVehiculo));
    const porcentajeInicial = Math.max(0, toNumber(c.porcentajeCuotaInicial));
    const cuotaInicial = valorVehiculo * porcentajeInicial / 100;
    const montoFinanciado = Math.max(0, valorVehiculo - cuotaInicial);
    const gastosIniciales = Math.max(0, toNumber(c.gastosAdministrativos)) + Math.max(0, toNumber(c.otrosCargos));
    const gastosPagadosAlInicio = paidAtStart(c) ? gastosIniciales : 0;
    const gastosFinanciados = paidAtStart(c) ? 0 : gastosIniciales;
    const principalCronograma = montoFinanciado + gastosFinanciados;
    return {
      ...c,
      valorVehiculo,
      porcentajeCuotaInicial: porcentajeInicial,
      cuotaInicial,
      montoFinanciado,
      gastosIniciales,
      gastosPagadosAlInicio,
      gastosFinanciados,
      principalCronograma,
      plazoMeses: Math.max(1, Math.round(toNumber(c.plazoMeses) || 1)),
      valorResidual: Math.max(0, toNumber(c.valorResidual) || valorVehiculo * 0.20),
      seguroDesgravamenMensual: Math.max(0, toNumber(c.seguroDesgravamenMensual)),
      seguroVehicularMensual: Math.max(0, toNumber(c.seguroVehicularMensual)),
      comisionMensual: Math.max(0, toNumber(c.comisionMensual))
    };
  }

  function financialPayment(principal, residual, rate, periods) {
    const vpResidual = residual / Math.pow(1 + rate, periods);
    const base = Math.max(0, principal - vpResidual);
    if (rate === 0) return base / periods;
    return base * rate / (1 - Math.pow(1 + rate, -periods));
  }

  function monthlyCharges(c, saldoInicial) {
    const desgravamen = saldoInicial * c.seguroDesgravamenMensual / 100;
    const vehicular = c.valorVehiculo * c.seguroVehicularMensual / 100;
    const comision = saldoInicial * c.comisionMensual / 100;
    return {
      desgravamen,
      vehicular,
      comision,
      total: desgravamen + vehicular + comision
    };
  }

  function buildSchedule(input, payments) {
    const c = baseData(input);
    const rate = monthlyRate(c);
    const periods = c.plazoMeses;
    const graceType = normalize(c.tipoGracia);
    const graceMonths = (graceType.includes('parcial') || graceType.includes('total')) ? Math.min(Math.max(0, Math.round(toNumber(c.mesesGracia) || 0)), Math.max(0, periods - 1)) : 0;
    const paid = new Map((payments || []).map(p => [Number(p.numeroCuota), p.estado]));
    const inicio = new Date(`${c.fechaDesembolso || new Date().toISOString().slice(0, 10)}T12:00:00`);
    const result = [];
    let saldo = c.principalCronograma;
    let cuotaFinanciera = 0;

    for (let i = 1; i <= periods; i += 1) {
      const isGrace = i <= graceMonths;
      const interes = saldo * rate;
      const cargos = monthlyCharges(c, saldo);
      const residualFinal = i === periods ? c.valorResidual : 0;
      let cuotaFinancieraPeriodo = 0;
      let capital = 0;
      let saldoFinal;
      if (isGrace && graceType.includes('parcial')) {
        cuotaFinancieraPeriodo = interes;
        capital = 0;
        saldoFinal = saldo;
      } else if (isGrace && graceType.includes('total')) {
        cuotaFinancieraPeriodo = 0;
        capital = 0;
        saldoFinal = saldo + interes;
      } else {
        if (!cuotaFinanciera) {
          cuotaFinanciera = financialPayment(saldo, c.valorResidual, rate, periods - i + 1);
        }
        cuotaFinancieraPeriodo = cuotaFinanciera;
        capital = Math.max(0, cuotaFinancieraPeriodo - interes);
        saldoFinal = saldo - capital - residualFinal;
      }
      const cuotaTotal = cuotaFinancieraPeriodo + cargos.total + residualFinal;
      if (Math.abs(saldoFinal) <= 0.01) saldoFinal = 0;
      const fecha = new Date(inicio);
      fecha.setMonth(fecha.getMonth() + i);
      result.push({
        numeroCuota: i,
        tipoPeriodo: isGrace ? (graceType.includes('total') ? 'Gracia total' : 'Gracia parcial') : 'Ordinario',
        fechaVencimiento: fecha.toISOString().slice(0, 10),
        saldoInicial: round(saldo),
        capital: round(capital),
        interes: round(interes),
        seguroDesgravamen: round(cargos.desgravamen),
        seguroVehicular: round(cargos.vehicular),
        comision: round(cargos.comision),
        seguroGastos: round(cargos.total),
        cuotaFinanciera: round(cuotaFinancieraPeriodo),
        cuotaTotal: round(cuotaTotal),
        saldoFinal: round(saldoFinal),
        estado: paid.get(i) || 'Pendiente',
        _cuotaTotal: cuotaTotal
      });
      saldo = saldoFinal;
    }
    return { c, rate, cuotaFinanciera, rows: result };
  }

  function van(rate, flows) {
    return flows.reduce((total, flow, index) => total + flow / Math.pow(1 + rate, index), 0);
  }

  function tir(flows) {
    if (!flows.length || flows.every(flow => flow >= 0) || flows.every(flow => flow <= 0)) return 0;
    let low = -0.999999;
    let high = 1;
    let fLow = van(low, flows);
    let fHigh = van(high, flows);
    let guard = 0;
    while (fLow * fHigh > 0 && high < 100 && guard < 80) {
      high *= 2;
      fHigh = van(high, flows);
      guard += 1;
    }
    if (fLow * fHigh > 0) return 0;
    for (let i = 0; i < 220; i += 1) {
      const mid = (low + high) / 2;
      const fMid = van(mid, flows);
      if (Math.abs(fMid) < 1e-8) return mid;
      if (fLow * fMid > 0) {
        low = mid;
        fLow = fMid;
      } else {
        high = mid;
      }
    }
    return (low + high) / 2;
  }

  function flows(input, payments) {
    const built = buildSchedule(input, payments);
    return [
      built.c.montoFinanciado - built.c.gastosPagadosAlInicio,
      ...built.rows.map(row => -row._cuotaTotal)
    ];
  }

  function indicators(input, payments) {
    const built = buildSchedule(input, payments);
    const flujos = [
      built.c.montoFinanciado - built.c.gastosPagadosAlInicio,
      ...built.rows.map(row => -row._cuotaTotal)
    ];
    const monthly = tir(flujos);
    const totalCuotas = built.rows.reduce((sum, row) => sum + row._cuotaTotal, 0);
    return {
      van: round(van(built.rate, flujos)),
      tirMensual: round(monthly * 100, 4),
      tcea: round((Math.pow(1 + monthly, 12) - 1) * 100),
      totalCuotas: round(totalCuotas),
      totalConGastosIniciales: round(totalCuotas + built.c.gastosPagadosAlInicio),
      totalConCuotaInicial: round(totalCuotas + built.c.gastosPagadosAlInicio + built.c.cuotaInicial)
    };
  }

  function complete(input) {
    const built = buildSchedule(input, []);
    const first = built.rows[0] || {};
    const firstOrdinary = built.rows.find(row => row.tipoPeriodo === 'Ordinario') || first;
    const ind = indicators(input, []);
    return {
      ...built.c,
      cuotaInicial: round(built.c.cuotaInicial),
      montoFinanciado: round(built.c.montoFinanciado),
      principalCronograma: round(built.c.principalCronograma),
      valorResidual: round(built.c.valorResidual),
      gastosIniciales: round(built.c.gastosIniciales),
      gastosPagadosAlInicio: round(built.c.gastosPagadosAlInicio),
      gastosFinanciados: round(built.c.gastosFinanciados),
      tem: round(built.rate * 100, 4),
      cuotaFinanciera: round(built.cuotaFinanciera),
      cargosPrimerMes: round(first.seguroGastos),
      cuotaMensual: round(firstOrdinary.cuotaTotal),
      primeraCuotaTotal: round(firstOrdinary.cuotaTotal),
      primerPagoTotal: round(first.cuotaTotal),
      totalCuotas: ind.totalCuotas,
      totalConGastosIniciales: ind.totalConGastosIniciales,
      desembolsoTotalCliente: ind.totalConCuotaInicial,
      tirMensual: ind.tirMensual,
      tcea: ind.tcea
    };
  }

  function schedule(input, payments) {
    return buildSchedule(input, payments).rows.map(({ _cuotaTotal, ...row }) => row);
  }

  window.Finance = globalThis.Finance = {
    complete,
    schedule,
    indicators,
    monthlyRate,
    flows,
    van,
    tir
  };
}());
