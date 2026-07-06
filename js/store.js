(function () {
  'use strict';

  const API_BASE = 'http://localhost:8081/api';

  // La clave de sesión nunca cambia (no depende del usuario)
  const SESSION_KEY = 'cv_session_html_v1';

  // Las claves de datos son dinámicas: incluyen el ID del usuario logueado
  function KEYS() {
    const s = getSession();
    const p = s?.idUsuario ? `_u${s.idUsuario}` : '';
    return {
      clientes:   `cv_clientes_html${p}_v1`,
      creditos:   `cv_creditos_html${p}_v1`,
      pagos:      `cv_pagos_html${p}_v1`,
      parametros: `cv_parametros_html${p}_v1`,
      seed:       `cv_seed_html${p}_v1`
    };
  }

  const clientesDemo = [
    { idCliente:1,codigo:'CL-001',nombres:'Juan',apellidoPaterno:'Pérez',apellidoMaterno:'Gómez',tipoDocumento:'DNI',numeroDocumento:'12345678',fechaNacimiento:'1990-04-12',correo:'juan.perez@email.com',telefono:'987654321',direccion:'Av. Javier Prado 1234',distrito:'San Isidro',provincia:'Lima',departamento:'Lima',estado:'Activo',fechaRegistro:'2026-01-10',creditosAsociados:1 },
    { idCliente:2,codigo:'CL-002',nombres:'Anita María',apellidoPaterno:'López',apellidoMaterno:'Silva',tipoDocumento:'DNI',numeroDocumento:'23456789',fechaNacimiento:'1992-06-21',correo:'anita.lopez@email.com',telefono:'912345678',direccion:'Av. Arequipa 640',distrito:'Lince',provincia:'Lima',departamento:'Lima',estado:'Pendiente',fechaRegistro:'2026-02-02',creditosAsociados:1 },
    { idCliente:3,codigo:'CL-003',nombres:'Luis Abel',apellidoPaterno:'Ramírez',apellidoMaterno:'Torres',tipoDocumento:'DNI',numeroDocumento:'34567890',fechaNacimiento:'1988-09-03',correo:'luis.ramirez@email.com',telefono:'976123456',direccion:'Jr. Los Olivos 331',distrito:'Los Olivos',provincia:'Lima',departamento:'Lima',estado:'Activo',fechaRegistro:'2026-02-18',creditosAsociados:1 },
    { idCliente:4,codigo:'CL-004',nombres:'Flor Lucía',apellidoPaterno:'Gómez',apellidoMaterno:'Rojas',tipoDocumento:'DNI',numeroDocumento:'45678901',fechaNacimiento:'1995-11-17',correo:'flor.gomez@email.com',telefono:'998765432',direccion:'Av. La Marina 900',distrito:'San Miguel',provincia:'Lima',departamento:'Lima',estado:'Actualizado',fechaRegistro:'2026-03-05',creditosAsociados:1 },
    { idCliente:5,codigo:'CL-005',nombres:'Adrián André',apellidoPaterno:'Ramos',apellidoMaterno:'Díaz',tipoDocumento:'DNI',numeroDocumento:'56789012',fechaNacimiento:'1987-01-26',correo:'adrian.ramos@email.com',telefono:'941234567',direccion:'Calle Las Begonias 210',distrito:'Santiago de Surco',provincia:'Lima',departamento:'Lima',estado:'Activo',fechaRegistro:'2026-03-16',creditosAsociados:1 }
  ];

  function credito(id, clienteId, clienteNombre, marca, modelo, monto, estado) {
    const cliente = clientesDemo.find(c => c.idCliente === clienteId);
    return {
      idCredito:id,codigo:`CR-${String(79-id).padStart(5,'0')}`,clienteId,clienteNombre,
      clienteDocumento:cliente.numeroDocumento,clienteCorreo:cliente.correo,clienteTelefono:cliente.telefono,clienteDireccion:cliente.direccion,
      marca,modelo,anio:2026,color:'Azul',moneda:'PEN',tipoVehiculo:'SUV',placa:`ABC-${120+id}`,valorVehiculo:monto/0.8,
      estadoVehiculo:'Nuevo',concesionario:`${marca} del Perú`,observacion:'',porcentajeCuotaInicial:20,montoFinanciado:monto,plazoMeses:60,
      tipoTasa:'Nominal anual (TNA)',tasaAnual:12.5,frecuenciaCapitalizacion:'Mensual',tipoGracia:'Ninguna',mesesGracia:0,
      metodoFinanciamiento:'Compra Inteligente',fechaDesembolso:'2026-06-30',seguroDesgravamenMensual:0.35,seguroVehicularMensual:0.60,
      comisionMensual:0.30,gastosAdministrativos:50,otrosCargos:250,tratamientoGastosIniciales:'Financiados',valorResidual:monto*0.25,
      tem:0,tcea:0,cuotaMensual:0,estado,fechaRegistro:'2026-05-02'
    };
  }

  const creditosDemo = [
    credito(1,1,'Juan Pérez Gómez','Toyota','Corolla Cross',64000,'Activo'),
    credito(2,2,'Anita María López Silva','Kia','Sportage',85000,'Activo'),
    credito(3,3,'Luis Abel Ramírez Torres','Hyundai','Tucson',90000,'Pendiente'),
    credito(4,4,'Flor Lucía Gómez Rojas','Mazda','CX-5',72000,'Finalizado'),
    credito(5,5,'Adrián André Ramos Díaz','Mitsubishi','Outlander',88700,'Activo')
  ];

  const pagosDemo = [
    { idPago:1,creditoId:1,numeroCuota:1,fechaPago:'2026-07-30',montoPagado:1585.80,medioPago:'Transferencia',codigoOperacion:'OP-000123',estado:'Pagado',observacion:'' },
    { idPago:2,creditoId:1,numeroCuota:2,fechaPago:'2026-08-30',montoPagado:1585.80,medioPago:'Tarjeta',codigoOperacion:'OP-000124',estado:'Pagado',observacion:'' },
    { idPago:3,creditoId:1,numeroCuota:3,fechaPago:'2026-09-30',montoPagado:1585.80,medioPago:'Efectivo',codigoOperacion:'OP-000125',estado:'Pagado',observacion:'' },
    { idPago:4,creditoId:1,numeroCuota:4,fechaPago:'2026-10-30',montoPagado:800,medioPago:'Transferencia',codigoOperacion:'OP-000126',estado:'Parcial',observacion:'Pago parcial coordinado.' }
  ];

  const parametrosDefault = {
    monedaBase:'Soles',anioFinanciero:'360 días',metodoAmortizacion:'Francés – Compra Inteligente',tipoTasa:'Nominal anual (TNA)',
    capitalizacion:'Mensual',tasaCronograma:'TEM',seguroDesgravamen:0.35,seguroVehicular:0.60,comisionMensual:0.30,
    gastosAdministrativos:50,valorResidualMaximo:30,periodoGraciaMaximo:3,plazoMaximo:84
  };

  function clone(value) { return JSON.parse(JSON.stringify(value)); }
  function read(key, fallback) { try { const value = localStorage.getItem(key); return value ? JSON.parse(value) : clone(fallback); } catch { return clone(fallback); } }
  function write(key, value) { localStorage.setItem(key, JSON.stringify(value)); return value; }
  function withoutRemovedDuplicateCredits(items) {
    const list = Array.isArray(items) ? items : [];
    return list.filter(credito => String(credito.codigo || '').trim() !== 'CR-00085');
  }
  function mergeById(primary, secondary, idField) {
    const map = new Map();
    (primary || []).forEach(item => map.set(Number(item[idField]) || item.codigo || JSON.stringify(item), item));
    (secondary || []).forEach(item => map.set(Number(item[idField]) || item.codigo || JSON.stringify(item), item));
    return [...map.values()];
  }
  function nextCreditCode(current, nextId) {
    const maxCode = Math.max(0, ...withoutRemovedDuplicateCredits(current).map(item => {
      const match = String(item.codigo || '').match(/^CR-(\d+)$/);
      return match ? Number(match[1]) : 0;
    }));
    let number = Math.max(78 + nextId, maxCode + 1);
    if (number === 85) number = 86;
    return `CR-${String(number).padStart(5,'0')}`;
  }

  function cleanupDuplicateCredits() {
    const keys = KEYS();
    const current = read(keys.creditos, []);
    const cleaned = withoutRemovedDuplicateCredits(current);
    if (cleaned.length !== current.length) write(keys.creditos, cleaned);
  }

  // Siembra datos iniciales según el usuario:
  // - Admin (idUsuario=1): datos de demostración
  // - Usuarios nuevos: arrays vacíos
  // Se ejecuta al cargar la página (si hay sesión activa) y después del login.
  function seedIfNeeded() {
    const s = getSession();
    if (!s) return; // sin sesión activa, no hay nada que sembrar
    const keys = KEYS();
    if (localStorage.getItem(keys.seed) === '1') return;
    const esAdmin = s.idUsuario === 1;
    write(keys.clientes,   esAdmin ? clientesDemo : []);
    write(keys.creditos,   esAdmin ? withoutRemovedDuplicateCredits(creditosDemo) : []);
    write(keys.pagos,      esAdmin ? pagosDemo : []);
    write(keys.parametros, parametrosDefault);
    localStorage.setItem(keys.seed, '1');
  }

  // Ejecutar al cargar (cubre el caso de recarga de página con sesión activa)
  seedIfNeeded();
  cleanupDuplicateCredits();

  async function request(path, options) {
    const s = getSession();
    const controller = new AbortController();
    const timer = setTimeout(() => controller.abort(), 1800);
    try {
      const response = await fetch(`${API_BASE}${path}`, {
        ...options,
        signal: controller.signal,
        headers: {
          'Content-Type': 'application/json',
          ...(s?.idUsuario ? { 'X-Usuario-Id': String(s.idUsuario) } : {}),
          ...(options?.headers || {})
        }
      });
      if (!response.ok) {
        let msg = `HTTP ${response.status}`;
        try { const body = await response.json(); if (body.message) msg = body.message; } catch (_) {}
        throw new Error(msg);
      }
      if (response.status === 204) return null;
      return await response.json();
    } finally { clearTimeout(timer); }
  }

  async function list(kind) {
    const keys = KEYS();
    const config = {
      clientes: { path:'/clientes', key:keys.clientes, fallback:[] },
      creditos:  { path:'/creditos', key:keys.creditos, fallback:[] },
      pagos:     { path:'/pagos',    key:keys.pagos,    fallback:[] }
    }[kind];
    try {
      const data = await request(config.path);
      // Si el API responde (incluso con array vacío), es la fuente de verdad.
      // Siempre escribir en localStorage para limpiar datos obsoletos de otra sesión.
      if (Array.isArray(data)) {
        if (kind === 'creditos') {
          // Si el API devuelve vacío, respetar eso (nuevo usuario sin créditos).
          // Si devuelve datos, hacer merge para preservar registros creados offline.
          if (data.length === 0) { write(config.key, []); return []; }
          const normalized = withoutRemovedDuplicateCredits(mergeById(data, read(config.key, []), 'idCredito'));
          write(config.key, normalized);
          return normalized;
        }
        write(config.key, data);
        return data;
      }
    } catch (_) {}
    // El API no respondió (backend caído) → usar localStorage como respaldo
    return read(config.key, config.fallback);
  }

  async function get(kind, id) {
    const plural = kind === 'cliente' ? 'clientes' : kind === 'credito' ? 'creditos' : 'pagos';
    const idField = kind === 'cliente' ? 'idCliente' : kind === 'credito' ? 'idCredito' : 'idPago';
    try { return await request(`/${plural}/${id}`); } catch (_) { return (await list(plural)).find(x => Number(x[idField]) === Number(id)) || null; }
  }

  async function save(kind, item) {
    const keys = KEYS();
    const plural = kind === 'cliente' ? 'clientes' : kind === 'credito' ? 'creditos' : 'pagos';
    const key = keys[plural];
    const idField = kind === 'cliente' ? 'idCliente' : kind === 'credito' ? 'idCredito' : 'idPago';
    const current = kind === 'credito' ? withoutRemovedDuplicateCredits(read(key, [])) : read(key, []);
    const payload = { ...item };
    const existingId = Number(payload[idField]) || 0;
    if (kind === 'credito' && !payload.fechaRegistro) {
      const previous = existingId ? current.find(x => Number(x[idField]) === existingId) : null;
      payload.fechaRegistro = previous?.fechaRegistro || new Date().toISOString().slice(0,10);
    }
    const nextId = existingId || Math.max(0, ...current.map(x => Number(x[idField]) || 0)) + 1;
    if (!existingId) payload[idField] = nextId;
    if (kind === 'credito' && !payload.codigo) payload.codigo = nextCreditCode(current, nextId);
    let saved;
    try {
      saved = await request(`/${plural}${existingId ? `/${existingId}` : ''}`, { method:existingId ? 'PUT' : 'POST', body:JSON.stringify(payload) });
      saved = { ...payload, ...(saved || {}), [idField]: existingId || Number(saved?.[idField]) || nextId };
    } catch (_) {
      saved = { ...payload, [idField]:nextId };
      if (kind === 'cliente' && !saved.codigo) saved.codigo = `CL-${String(nextId).padStart(3,'0')}`;
      if (kind === 'credito' && !saved.codigo) saved.codigo = nextCreditCode(current, nextId);
    }
    if (!saved || !Number(saved[idField])) throw new Error(`No se pudo guardar ${kind}: falta ${idField}.`);
    const normalizedCurrent = kind === 'credito' ? withoutRemovedDuplicateCredits(current) : current;
    const index = normalizedCurrent.findIndex(x => Number(x[idField]) === Number(saved[idField]));
    if (index >= 0) normalizedCurrent[index] = saved; else normalizedCurrent.push(saved);
    write(key, kind === 'credito' ? withoutRemovedDuplicateCredits(normalizedCurrent) : normalizedCurrent);
    return saved;
  }

  async function removeCliente(id) {
    const keys = KEYS();
    try { await request(`/clientes/${id}`, { method:'DELETE' }); } catch (_) {}
    write(keys.clientes, read(keys.clientes, []).filter(x => Number(x.idCliente) !== Number(id)));
  }

  async function backendStatus() { try { await request('/estado'); return true; } catch { return false; } }

  function getSession() {
    try { return JSON.parse(sessionStorage.getItem(SESSION_KEY) || 'null'); } catch { return null; }
  }

  async function login(email, password) {
    try {
      const data = await request('/auth/login', {
        method: 'POST',
        body: JSON.stringify({ email: email.trim(), contrasena: password })
      });
      sessionStorage.setItem(SESSION_KEY, JSON.stringify({
        idUsuario: data.idUsuario,
        nombre: data.nombre,
        usuario: data.email
      }));
      // Sembrar datos para este usuario si es la primera vez que accede
      seedIfNeeded();
      return true;
    } catch (_) {
      return false;
    }
  }

  async function registrar(nombre, email, password) {
    return await request('/auth/registro', {
      method: 'POST',
      body: JSON.stringify({ nombre, email, contrasena: password })
    });
  }

  function logout() { sessionStorage.removeItem(SESSION_KEY); }

  function resetDemo() {
    const keys = KEYS();
    write(keys.clientes, clientesDemo);
    write(keys.creditos, withoutRemovedDuplicateCredits(creditosDemo));
    write(keys.pagos, pagosDemo);
    write(keys.parametros, parametrosDefault);
  }

  window.Store = globalThis.Store = {
    list, get, save, removeCliente, backendStatus, getSession, login, registrar, logout, resetDemo,
    getParametros: () => read(KEYS().parametros, parametrosDefault),
    saveParametros: value => write(KEYS().parametros, value),
    resetParametros: () => write(KEYS().parametros, parametrosDefault),
    local: { read, write, keys: KEYS },
    defaults: { parametros: parametrosDefault }
  };
}());
