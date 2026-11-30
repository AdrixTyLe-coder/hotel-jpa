-- 1. Hoteles
INSERT INTO hoteles (id, nombre, ciudad, direccion, estrellas) VALUES 
(1, 'Hotel Costa Mar', 'Pontevedra', 'Av. de la Playa 12', 4),
(2, 'Gran Hotel Urbano', 'Vigo', 'Calle Príncipe 45', 5);

-- 2. Tipos de habitación
INSERT INTO tipos_habitacion (id, nombre, capacidad_maxima, precio_noche) VALUES 
(1, 'Individual', 1, 60.00),
(2, 'Doble', 2, 95.00),
(3, 'Suite Junior', 4, 180.00);

-- 3. Habitaciones (notice que el número '101' se repite en hoteles distintos sin dar error)
INSERT INTO habitaciones (id, numero, planta, vistas_mar, estado, hotel_id, tipo_id) VALUES 
(1, '101', 1, 1, 'DISPONIBLE', 1, 2),
(2, '102', 1, 0, 'OCUPADA', 1, 1),
(3, '201', 2, 1, 'DISPONIBLE', 1, 3),
(4, '101', 1, 0, 'DISPONIBLE', 2, 2);

-- 4. Huéspedes (titular y acompañante)
INSERT INTO huespedes (id, documento, nombre, apellidos, nacionalidad, fecha_nacimiento, telefono, email) VALUES 
(1, '12345678A', 'Carlos', 'Gómez López', 'España', '1992-05-14', '600111222', 'carlos@email.com'),
(2, '87654321B', 'Laura', 'Pérez Ruiz', 'España', '1995-08-20', NULL, NULL);

-- 5. Servicios extra
INSERT INTO servicios_extra (id, nombre, precio) VALUES 
(1, 'Desayuno buffet', 12.50),
(2, 'Parking subterráneo', 15.00),
(3, 'Circuito Spa', 30.00);

-- 6. Reserva (3 noches en la habitación 1 para Carlos)
INSERT INTO reservas (id, localizador, fecha_reserva, fecha_entrada, fecha_salida, num_adultos, num_ninos, estado, precio_total, habitacion_id, titular_id) VALUES 
(1, 'HX7K2P', '2026-11-25 10:30:00', '2026-12-01', '2026-12-04', 2, 0, 'CHECK_IN', 285.00, 1, 1);

-- 7. Tabla intermedia N:M (Laura va como acompañante en la reserva 1)
INSERT INTO reserva_acompanantes (reserva_id, huesped_id) VALUES 
(1, 2);

-- 8. Consumos cargados a la reserva (2 desayunos y 1 parking)
INSERT INTO consumos (id, fecha, cantidad, importe, reserva_id, servicio_id) VALUES 
(1, '2026-12-02', 2, 25.00, 1, 1),
(2, '2026-12-02', 1, 15.00, 1, 2);

-- 9. Factura emitida (285.00 alojamiento + 40.00 consumos = 325.00 base + 10% IVA)
INSERT INTO facturas (id, numero, fecha_emision, base_imponible, porcentaje_iva, total, reserva_id) VALUES 
(1, 'F-2026-00001', '2026-12-04', 325.00, 10.00, 357.50, 1);