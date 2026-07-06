INSERT INTO usuarios (nombre, email, contrasena, estado, fecha_registro) VALUES
('Administrador', 'admin1@gmail.com', '$2a$10$53Wm5nOSTa/gzuwCosijtuZ3WHM.z0AUJ18L/3YSgPj4dJevG5Q7m', 'Activo', '2026-01-01');

INSERT INTO clientes (codigo, nombres, apellido_paterno, apellido_materno, tipo_documento, numero_documento, fecha_nacimiento, correo, telefono, direccion, distrito, provincia, departamento, estado, fecha_registro, usuario_id) VALUES
('CL-001', 'Juan', 'Pérez', 'Gómez', 'DNI', '12345678', '1990-04-12', 'juan.perez@email.com', '987654321', 'Av. Javier Prado 1234', 'San Isidro', 'Lima', 'Lima', 'Activo', '2026-01-10', 1),
('CL-002', 'Anita María', 'López', 'Silva', 'DNI', '23456789', '1992-06-21', 'anita.lopez@email.com', '912345678', 'Av. Arequipa 640', 'Lince', 'Lima', 'Lima', 'Pendiente', '2026-02-02', 1),
('CL-003', 'Luis Abel', 'Ramírez', 'Torres', 'DNI', '34567890', '1988-09-03', 'luis.ramirez@email.com', '976123456', 'Jr. Los Olivos 331', 'Los Olivos', 'Lima', 'Lima', 'Activo', '2026-02-18', 1),
('CL-004', 'Flor Lucía', 'Gómez', 'Rojas', 'DNI', '45678901', '1995-11-17', 'flor.gomez@email.com', '998765432', 'Av. La Marina 900', 'San Miguel', 'Lima', 'Lima', 'Actualizado', '2026-03-05', 1),
('CL-005', 'Adrián André', 'Ramos', 'Díaz', 'DNI', '56789012', '1987-01-26', 'adrian.ramos@email.com', '941234567', 'Calle Las Begonias 210', 'Surco', 'Lima', 'Lima', 'Activo', '2026-03-16', 1);

INSERT INTO creditos (codigo, cliente_id, marca, modelo, anio, color, moneda, tipo_vehiculo, placa, valor_vehiculo, estado_vehiculo, concesionario, observacion, porcentaje_cuota_inicial, monto_financiado, plazo_meses, tipo_tasa, tasa_anual, frecuencia_capitalizacion, tipo_gracia, meses_gracia, metodo_financiamiento, fecha_desembolso, seguro_desgravamen_mensual, seguro_vehicular_mensual, comision_mensual, gastos_administrativos, otros_cargos, tratamiento_gastos_iniciales, valor_residual, tem, tcea, cuota_mensual, estado, fecha_registro, usuario_id) VALUES
('CR-00078', 1, 'Toyota', 'Corolla Cross', 2026, 'Azul', 'PEN', 'SUV', 'ABC-121', 80000.00, 'Nuevo', 'Toyota del Perú', '', 20.00, 64000.00, 60, 'Nominal anual (TNA)', 12.5000, 'Mensual', 'Ninguna', 0, 'Compra Inteligente', '2026-06-30', 0.3500, 0.6000, 0.3000, 50.00, 250.00, 'Financiados', 16000.00, 0.0000, 0.0000, 0.00, 'Activo', '2026-05-02', 1),
('CR-00077', 2, 'Kia', 'Sportage', 2026, 'Gris', 'PEN', 'SUV', 'ABC-122', 106250.00, 'Nuevo', 'Kia Perú', '', 20.00, 85000.00, 60, 'Nominal anual (TNA)', 13.2000, 'Mensual', 'Ninguna', 0, 'Compra Inteligente', '2026-06-15', 0.3500, 0.6000, 0.3000, 50.00, 250.00, 'Financiados', 21250.00, 0.0000, 0.0000, 0.00, 'Activo', '2026-04-28', 1),
('CR-00076', 3, 'Hyundai', 'Tucson', 2026, 'Blanco', 'PEN', 'SUV', 'ABC-123', 112500.00, 'Nuevo', 'Hyundai Perú', '', 20.00, 90000.00, 60, 'Nominal anual (TNA)', 10.5000, 'Mensual', 'Ninguna', 0, 'Compra Inteligente', '2026-07-01', 0.3500, 0.6000, 0.3000, 50.00, 250.00, 'Financiados', 22500.00, 0.0000, 0.0000, 0.00, 'Pendiente', '2026-04-15', 1),
('CR-00075', 4, 'Mazda', 'CX-5', 2025, 'Rojo', 'PEN', 'SUV', 'ABC-124', 90000.00, 'Nuevo', 'Mazda Perú', '', 20.00, 72000.00, 48, 'Nominal anual (TNA)', 11.0000, 'Mensual', 'Ninguna', 0, 'Compra Inteligente', '2025-12-20', 0.3500, 0.6000, 0.3000, 50.00, 250.00, 'Financiados', 18000.00, 0.0000, 0.0000, 0.00, 'Finalizado', '2026-04-10', 1),
('CR-00074', 5, 'Mitsubishi', 'Outlander', 2026, 'Negro', 'PEN', 'SUV', 'ABC-125', 110875.00, 'Nuevo', 'Mitsubishi Perú', '', 20.00, 88700.00, 60, 'Nominal anual (TNA)', 10.8000, 'Mensual', 'Ninguna', 0, 'Compra Inteligente', '2026-06-10', 0.3500, 0.6000, 0.3000, 50.00, 250.00, 'Financiados', 22175.00, 0.0000, 0.0000, 0.00, 'Activo', '2026-04-01', 1);

INSERT INTO pagos (credito_id, numero_cuota, fecha_pago, monto_pagado, medio_pago, codigo_operacion, estado, observacion) VALUES
(1, 1, '2026-07-30', 1585.80, 'Transferencia', 'OP-000123', 'Pagado', ''),
(1, 2, '2026-08-30', 1585.80, 'Tarjeta', 'OP-000124', 'Pagado', ''),
(1, 3, '2026-09-30', 1585.80, 'Efectivo', 'OP-000125', 'Pagado', ''),
(1, 4, '2026-10-30', 800.00, 'Transferencia', 'OP-000126', 'Parcial', 'Pago parcial coordinado.'),
(2, 1, '2026-07-15', 1988.40, 'Transferencia', 'OP-000201', 'Pagado', '');
