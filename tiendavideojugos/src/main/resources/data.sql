-- =====================================================================
-- GameStore - data.sql (datos de ejemplo). Ids explícitos para enlazar las claves foráneas.
-- =====================================================================

-- ---------- Categoria ----------
INSERT INTO categoria (id, nombre, descripcion, activa) VALUES
(1, 'Acción',      'Juegos de ritmo rápido, combates y reflejos.', TRUE),
(2, 'Aventura',    'Exploración, puzles e historias inmersivas.', TRUE),
(3, 'RPG',         'Juegos de rol con progresión de personaje y mundos abiertos.', TRUE),
(4, 'Deportes',    'Simuladores de fútbol, baloncesto, carreras y más.', TRUE),
(5, 'Estrategia',  'Planificación, gestión de recursos y toma de decisiones.', TRUE),
(6, 'Indie',       'Títulos independientes con propuestas originales.', TRUE),
(7, 'Simulación',  'Simuladores de vida, vuelo y gestión (categoría en desuso).', FALSE),
(8, 'Plataformas', 'Saltos y recorridos por niveles.', TRUE),
(9, 'Terror', 'Historias de suspense y escenarios inquietantes.', TRUE),
(10, 'Puzles', 'Resolución de acertijos y problemas.', TRUE),
(11, 'Carreras', 'Competiciones de velocidad y conducción.', TRUE),
(12, 'Sigilo', 'Infiltración y planificación de movimientos.', FALSE),
(13, 'Supervivencia', 'Gestión de recursos en entornos difíciles.', TRUE),
(14, 'Narrativa', 'Historias centradas en personajes y decisiones.', TRUE),
(15, 'Ritmo', 'Desafíos musicales y coordinación.', TRUE),
(16, 'Lucha', 'Combates entre personajes con habilidades propias.', TRUE),
(17, 'Cartas', 'Partidas basadas en mazos y estrategia.', FALSE),
(18, 'Construcción', 'Creación y gestión de estructuras.', TRUE),
(19, 'Arcade', 'Partidas breves con puntuaciones y desafíos.', TRUE),
(20, 'Educativos', 'Aprendizaje mediante retos interactivos.', TRUE),
(21, 'Tácticos', 'Planificación de unidades por turnos.', TRUE),
(22, 'Fantasía', 'Aventuras en mundos imaginarios.', FALSE);

-- ---------- FichaTecnica ----------
INSERT INTO ficha_tecnica (id, sistema_operativo, procesador, memoria_ram_gb, espacio_disco_gb, requiere_internet) VALUES
(1,  'Nintendo Switch OS', 'NVIDIA Custom Tegra X1',  4,  16, FALSE),
(2,  'PlayStation 5 OS',   'AMD Zen 2 8 núcleos',    16,  50, FALSE),
(3,  'PlayStation 5 OS',   'AMD Zen 2 8 núcleos',    16, 100, TRUE),
(4,  'Nintendo Switch OS', 'NVIDIA Custom Tegra X1',  4,   3, FALSE),
(5,  'Windows 10 64-bit',  'Intel Core i5-4430',      8,  15, FALSE),
(6,  'Windows 10 64-bit',  'Intel Core i7-6700',     12,  70, FALSE),
(7,  'Nintendo Switch OS', 'NVIDIA Custom Tegra X1',  4,   8, TRUE),
(8,  'PlayStation 5 OS',   'AMD Zen 2 8 núcleos',    16,  90, FALSE),
(9,  'Windows 11 64-bit',  'AMD Ryzen 5 3600',       16,  60, FALSE),
(10, 'Windows 10 64-bit',  'Intel Core i3-3240',      4,   5, FALSE);

-- ---------- Plataforma ----------
INSERT INTO plataforma (id, nombre, fabricante, generacion, fecha_lanzamiento, es_portatil) VALUES
(1, 'Nintendo Switch', 'Nintendo',  'Octava',    '2017-03-03', TRUE),
(2, 'PlayStation 5',   'Sony',      'Novena',    '2020-11-12', FALSE),
(3, 'Xbox Series X',   'Microsoft', 'Novena',    '2020-11-10', FALSE),
(4, 'PC (Windows)',    'Microsoft', 'No aplica', '1985-11-20', FALSE),
(5, 'Steam Deck',      'Valve',     'Octava',    '2022-02-25', TRUE);

-- ---------- Desarrolladora ----------
INSERT INTO desarrolladora (id, nombre, pais_origen, fecha_fundacion, pagina_web) VALUES
(1, 'Nintendo',            'Japón',          '1889-09-23', 'https://www.nintendo.com'),
(2, 'FromSoftware',        'Japón',          '1986-11-01', 'https://www.fromsoftware.jp'),
(3, 'Electronic Arts',     'Estados Unidos', '1982-05-27', 'https://www.ea.com'),
(4, 'Supergiant Games',    'Estados Unidos', '2009-07-01', 'https://www.supergiantgames.com'),
(5, 'Firaxis Games',       'Estados Unidos', '1996-05-01', 'https://www.firaxis.com'),
(6, 'CD Projekt Red',      'Polonia',        '2002-02-01', 'https://www.cdprojektred.com'),
(7, 'Santa Monica Studio', 'Estados Unidos', '1999-01-01', 'https://sms.playstation.com'),
(8, 'ConcernedApe',        'Estados Unidos', '2012-01-01', 'https://www.stardewvalley.net'),
(9, 'Bruma Studio', 'España', '2009-10-10', NULL),
(10, 'Pixel Cobalto', 'España', '2010-11-11', NULL),
(11, 'North Lantern Games', 'Canadá', '2011-12-12', NULL),
(12, 'Aurora Maple Studio', 'Canadá', '2012-01-13', NULL),
(13, 'Kumo Interactive', 'Japón', '2013-02-14', NULL),
(14, 'Sakura Forge', 'Japón', '2014-03-15', NULL),
(15, 'Harbor Finch Games', 'Reino Unido', '2015-04-16', NULL),
(16, 'Silver Vale Studio', 'Reino Unido', '2016-05-17', NULL),
(17, 'Lumen Fox', 'Francia', '2017-06-18', NULL),
(18, 'Atelier Cometa', 'Francia', '2018-07-19', NULL),
(19, 'Amber Pine Games', 'Finlandia', '2019-08-20', NULL),
(20, 'Fjord Pixel', 'Noruega', '2000-09-21', NULL),
(21, 'Copper Kite Studio', 'Estados Unidos', '2001-10-22', NULL),
(22, 'Red Meadow Games', 'Estados Unidos', '2002-11-23', NULL),
(23, 'Blue Ember Studio', 'Suecia', '2003-12-24', NULL),
(24, 'Moss Circuit', 'Dinamarca', '2004-01-25', NULL),
(25, 'Cedar Moon Games', 'Australia', '2005-02-26', NULL),
(26, 'Quartz Koala', 'Australia', '2006-03-27', NULL),
(27, 'Solar Gecko Studio', 'Brasil', '2007-04-01', NULL),
(28, 'Maré Digital', 'Brasil', '2008-05-02', NULL),
(29, 'Olive Byte', 'Italia', '2009-06-03', NULL),
(30, 'Asteria Works', 'Italia', '2010-07-04', NULL),
(31, 'White Birch Games', 'Polonia', '2011-08-05', NULL),
(32, 'Vistula Pixel', 'Polonia', '2012-09-06', NULL),
(33, 'Moon Harbor Studio', 'Corea del Sur', '2013-10-07', NULL);

-- ---------- Videojuego ----------
-- (id, titulo, descripcion, precio, stock, fecha_lanzamiento, imagen, es_multijugador,
--  categoria_id, ficha_tecnica_id, plataforma_id, desarrolladora_id)
INSERT INTO videojuego (id, titulo, descripcion, precio, stock, fecha_lanzamiento, imagen, es_multijugador, categoria_id, ficha_tecnica_id, plataforma_id, desarrolladora_id) VALUES
(1,  'The Legend of Zelda: Tears of the Kingdom', 'Link explora los cielos y las profundidades de Hyrule en esta aventura épica.', 59.99, 25, '2023-05-12', NULL, FALSE, 2, 1,    1, 1),
(2,  'Elden Ring',                                'Un enorme mundo abierto de fantasía oscura creado junto a George R. R. Martin.', 59.99, 18, '2022-02-25', NULL, FALSE, 3, 2,    2, 2),
(3,  'EA Sports FC 24',                           'La nueva generación del fútbol con HyperMotionV y modos online.', 69.99, 40, '2023-09-29', NULL, TRUE,  4, 3,    2, 3),
(4,  'Hades',                                     'Roguelike de acción en el que escapas del inframundo griego.', 24.99, 30, '2020-09-17', NULL, FALSE, 6, 4,    1, 4),
(5,  'Sid Meier''s Civilization VI',              'Construye un imperio capaz de resistir el paso del tiempo.', 29.99, 15, '2016-10-21', NULL, TRUE,  5, 5,    4, 5),
(6,  'Cyberpunk 2077',                            'RPG de acción en Night City, una megalópolis obsesionada con el poder.', 39.99, 22, '2020-12-10', NULL, FALSE, 3, 6,    4, 6),
(7,  'Mario Kart 8 Deluxe',                       'Carreras frenéticas con objetos y circuitos de toda la saga.', 49.99, 35, '2017-04-28', NULL, TRUE,  1, 7,    1, 1),
(8,  'God of War Ragnarök',                       'Kratos y Atreus se enfrentan al fin del mundo nórdico.', 69.99, 20, '2022-11-09', NULL, FALSE, 1, 8,    2, 7),
(9,  'Stardew Valley',                            'Hereda una granja, cultiva, pesca y haz amigos en el pueblo.', 14.99, 50, '2016-02-26', NULL, TRUE,  6, NULL, 4, 8),
(10, 'The Witcher 3: Wild Hunt',                  'Geralt de Rivia busca a su hija adoptiva en un vasto mundo abierto.', 29.99, 12, '2015-05-19', NULL, FALSE, 3, NULL, 4, 6),
(11, 'Saltos de Luma', 'Saltos de Luma: juego de plataformas con desafíos y escenarios propios.', 39.99, 21, '2023-12-12', NULL, FALSE, 8, NULL, 2, 9),
(12, 'El Jardín Vertical', 'El Jardín Vertical: juego de plataformas con desafíos y escenarios propios.', 14.99, 22, '2024-01-13', NULL, TRUE, 8, NULL, 3, 10),
(13, 'Nubes de Papel', 'Nubes de Papel: juego de plataformas con desafíos y escenarios propios.', 19.99, 23, '2025-02-14', NULL, FALSE, 8, NULL, 4, 11),
(14, 'Torres de Cristal', 'Torres de Cristal: juego de plataformas con desafíos y escenarios propios.', 24.99, 24, '2019-03-15', NULL, FALSE, 8, NULL, 5, 12),
(15, 'El Faro Silente', 'El Faro Silente: juego de terror con desafíos y escenarios propios.', 29.99, 25, '2020-04-16', NULL, TRUE, 9, NULL, 1, 13),
(16, 'Habitación 13', 'Habitación 13: juego de terror con desafíos y escenarios propios.', 34.99, 26, '2021-05-17', NULL, FALSE, 9, NULL, 2, 14),
(17, 'Sombras del Andén', 'Sombras del Andén: juego de terror con desafíos y escenarios propios.', 39.99, 27, '2022-06-18', NULL, FALSE, 9, NULL, 3, 15),
(18, 'La Casa de Sal', 'La Casa de Sal: juego de terror con desafíos y escenarios propios.', 14.99, 28, '2023-07-19', NULL, TRUE, 9, NULL, 4, 16),
(19, 'Espejos de Tinta', 'Espejos de Tinta: juego de puzles con desafíos y escenarios propios.', 19.99, 29, '2024-08-20', NULL, FALSE, 10, NULL, 5, 17),
(20, 'Clave de Jade', 'Clave de Jade: juego de puzles con desafíos y escenarios propios.', 24.99, 30, '2025-09-21', NULL, FALSE, 10, NULL, 1, 18),
(21, 'El Reloj Partido', 'El Reloj Partido: juego de puzles con desafíos y escenarios propios.', 29.99, 31, '2019-10-22', NULL, TRUE, 10, NULL, 2, 19),
(22, 'Labores de Luz', 'Labores de Luz: juego de puzles con desafíos y escenarios propios.', 34.99, 32, '2020-11-23', NULL, FALSE, 10, NULL, 3, 20),
(23, 'Circuito Boreal', 'Circuito Boreal: juego de carreras con desafíos y escenarios propios.', 39.99, 33, '2021-12-24', NULL, FALSE, 11, NULL, 4, 21),
(24, 'Velocidad de Cobre', 'Velocidad de Cobre: juego de carreras con desafíos y escenarios propios.', 14.99, 34, '2022-01-25', NULL, TRUE, 11, NULL, 5, 22),
(25, 'Rally del Valle', 'Rally del Valle: juego de carreras con desafíos y escenarios propios.', 19.99, 35, '2023-02-26', NULL, FALSE, 11, NULL, 1, 23),
(26, 'Curva Solar', 'Curva Solar: juego de carreras con desafíos y escenarios propios.', 24.99, 36, '2024-03-27', NULL, FALSE, 11, NULL, 2, 24),
(27, 'Niebla Urbana', 'Niebla Urbana: juego de sigilo con desafíos y escenarios propios.', 29.99, 37, '2025-04-01', NULL, TRUE, 12, NULL, 3, 25),
(28, 'Agente de Medianoche', 'Agente de Medianoche: juego de sigilo con desafíos y escenarios propios.', 34.99, 38, '2019-05-02', NULL, FALSE, 12, NULL, 4, 26),
(29, 'Ruta Invisible', 'Ruta Invisible: juego de sigilo con desafíos y escenarios propios.', 39.99, 39, '2020-06-03', NULL, FALSE, 12, NULL, 5, 27),
(30, 'Código Umbral', 'Código Umbral: juego de sigilo con desafíos y escenarios propios.', 14.99, 40, '2021-07-04', NULL, TRUE, 12, NULL, 1, 28),
(31, 'Isla de Ceniza', 'Isla de Ceniza: juego de supervivencia con desafíos y escenarios propios.', 19.99, 41, '2022-08-05', NULL, FALSE, 13, NULL, 2, 29),
(32, 'Último Refugio', 'Último Refugio: juego de supervivencia con desafíos y escenarios propios.', 24.99, 42, '2023-09-06', NULL, FALSE, 13, NULL, 3, 30),
(33, 'Horizonte Salvaje', 'Horizonte Salvaje: juego de supervivencia con desafíos y escenarios propios.', 29.99, 43, '2024-10-07', NULL, TRUE, 13, NULL, 4, 31),
(34, 'Bosque Sin Fin', 'Bosque Sin Fin: juego de supervivencia con desafíos y escenarios propios.', 34.99, 44, '2025-11-08', NULL, FALSE, 13, NULL, 5, 32),
(35, 'Cartas desde Abril', 'Cartas desde Abril: juego de narrativa con desafíos y escenarios propios.', 39.99, 45, '2019-12-09', NULL, FALSE, 14, NULL, 1, 33),
(36, 'Voces del Puerto', 'Voces del Puerto: juego de narrativa con desafíos y escenarios propios.', 14.99, 10, '2020-01-10', NULL, TRUE, 14, NULL, 2, 9),
(37, 'El Tren de las Seis', 'El Tren de las Seis: juego de narrativa con desafíos y escenarios propios.', 19.99, 11, '2021-02-11', NULL, FALSE, 14, NULL, 3, 10),
(38, 'Memorias de Ámbar', 'Memorias de Ámbar: juego de narrativa con desafíos y escenarios propios.', 24.99, 12, '2022-03-12', NULL, FALSE, 14, NULL, 4, 11),
(39, 'Pulso Neón', 'Pulso Neón: juego de ritmo con desafíos y escenarios propios.', 29.99, 13, '2023-04-13', NULL, TRUE, 15, NULL, 5, 12),
(40, 'Melodía Orbital', 'Melodía Orbital: juego de ritmo con desafíos y escenarios propios.', 34.99, 14, '2024-05-14', NULL, FALSE, 15, NULL, 1, 13),
(41, 'Compás de Cristal', 'Compás de Cristal: juego de ritmo con desafíos y escenarios propios.', 39.99, 15, '2025-06-15', NULL, FALSE, 15, NULL, 2, 14),
(42, 'Ritmo de Barrio', 'Ritmo de Barrio: juego de ritmo con desafíos y escenarios propios.', 14.99, 16, '2019-07-16', NULL, TRUE, 15, NULL, 3, 15),
(43, 'Puños de Jade', 'Puños de Jade: juego de lucha con desafíos y escenarios propios.', 19.99, 17, '2020-08-17', NULL, FALSE, 16, NULL, 4, 16),
(44, 'Arena del Alba', 'Arena del Alba: juego de lucha con desafíos y escenarios propios.', 24.99, 18, '2021-09-18', NULL, FALSE, 16, NULL, 5, 17),
(45, 'Duelo Carmesí', 'Duelo Carmesí: juego de lucha con desafíos y escenarios propios.', 29.99, 19, '2022-10-19', NULL, TRUE, 16, NULL, 1, 18),
(46, 'Guantes de Titanio', 'Guantes de Titanio: juego de lucha con desafíos y escenarios propios.', 34.99, 20, '2023-11-20', NULL, FALSE, 16, NULL, 2, 19),
(47, 'Mazo de Bruma', 'Mazo de Bruma: juego de cartas con desafíos y escenarios propios.', 39.99, 21, '2024-12-21', NULL, FALSE, 17, NULL, 3, 20),
(48, 'Cartas del Estuario', 'Cartas del Estuario: juego de cartas con desafíos y escenarios propios.', 14.99, 22, '2025-01-22', NULL, TRUE, 17, NULL, 4, 21),
(49, 'Sello Arcano', 'Sello Arcano: juego de cartas con desafíos y escenarios propios.', 19.99, 23, '2019-02-23', NULL, FALSE, 17, NULL, 5, 22),
(50, 'Reyes de Papel', 'Reyes de Papel: juego de cartas con desafíos y escenarios propios.', 24.99, 24, '2020-03-24', NULL, FALSE, 17, NULL, 1, 23),
(51, 'Pueblo de Roble', 'Pueblo de Roble: juego de construcción con desafíos y escenarios propios.', 29.99, 25, '2021-04-25', NULL, TRUE, 18, NULL, 2, 24),
(52, 'Ciudad Ladera', 'Ciudad Ladera: juego de construcción con desafíos y escenarios propios.', 34.99, 26, '2022-05-26', NULL, FALSE, 18, NULL, 3, 25),
(53, 'Arquitectos del Viento', 'Arquitectos del Viento: juego de construcción con desafíos y escenarios propios.', 39.99, 27, '2023-06-27', NULL, FALSE, 18, NULL, 4, 26),
(54, 'Puerto Modular', 'Puerto Modular: juego de construcción con desafíos y escenarios propios.', 14.99, 28, '2024-07-01', NULL, TRUE, 18, NULL, 5, 27),
(55, 'Astro Rebote', 'Astro Rebote: juego de arcade con desafíos y escenarios propios.', 19.99, 29, '2025-08-02', NULL, FALSE, 19, NULL, 1, 28),
(56, 'Túnel Vector', 'Túnel Vector: juego de arcade con desafíos y escenarios propios.', 24.99, 30, '2019-09-03', NULL, FALSE, 19, NULL, 2, 29),
(57, 'Moto de Luz', 'Moto de Luz: juego de arcade con desafíos y escenarios propios.', 29.99, 31, '2020-10-04', NULL, TRUE, 19, NULL, 3, 30),
(58, 'Bucle Pixel', 'Bucle Pixel: juego de arcade con desafíos y escenarios propios.', 34.99, 32, '2021-11-05', NULL, FALSE, 19, NULL, 4, 31),
(59, 'Atlas Curioso', 'Atlas Curioso: juego de educativos con desafíos y escenarios propios.', 39.99, 33, '2022-12-06', NULL, FALSE, 20, NULL, 5, 32),
(60, 'Laboratorio Numérico', 'Laboratorio Numérico: juego de educativos con desafíos y escenarios propios.', 14.99, 34, '2023-01-07', NULL, TRUE, 20, NULL, 1, 33),
(61, 'Viaje al Océano', 'Viaje al Océano: juego de educativos con desafíos y escenarios propios.', 19.99, 35, '2024-02-08', NULL, FALSE, 20, NULL, 2, 9),
(62, 'Palabras al Vuelo', 'Palabras al Vuelo: juego de educativos con desafíos y escenarios propios.', 24.99, 36, '2025-03-09', NULL, FALSE, 20, NULL, 3, 10),
(63, 'Escuadrón Boreal', 'Escuadrón Boreal: juego de tácticos con desafíos y escenarios propios.', 29.99, 37, '2019-04-10', NULL, TRUE, 21, NULL, 4, 11),
(64, 'Frente de Niebla', 'Frente de Niebla: juego de tácticos con desafíos y escenarios propios.', 34.99, 38, '2020-05-11', NULL, FALSE, 21, NULL, 5, 12),
(65, 'Tablero de Acero', 'Tablero de Acero: juego de tácticos con desafíos y escenarios propios.', 39.99, 39, '2021-06-12', NULL, FALSE, 21, NULL, 1, 13),
(66, 'Misión Estuario', 'Misión Estuario: juego de tácticos con desafíos y escenarios propios.', 14.99, 40, '2022-07-13', NULL, TRUE, 21, NULL, 2, 14),
(67, 'Corona de Musgo', 'Corona de Musgo: juego de fantasía con desafíos y escenarios propios.', 19.99, 41, '2023-08-14', NULL, FALSE, 22, NULL, 3, 15),
(68, 'Reinos del Alba', 'Reinos del Alba: juego de fantasía con desafíos y escenarios propios.', 24.99, 42, '2024-09-15', NULL, FALSE, 22, NULL, 4, 16);

-- ---------- Clientes ----------
INSERT INTO clientes (id, nombre, apellidos, dni, correo, telefono, fecha_registro, direccion, es_premium) VALUES
(1, 'Lucía',  'Martín Gómez',   '12345678Z', 'lucia.martin@correo.es',   '600111222', '2023-01-15', 'Calle Sol 12, Sevilla',     TRUE),
(2, 'Pablo',  'Ruiz Fernández', '23456789D', 'pablo.ruiz@correo.es',     '600222333', '2023-03-02', 'Av. de la Paz 45, Carmona', FALSE),
(3, 'Marta',  'López Sánchez',  '34567890V', 'marta.lopez@correo.es',    '600333444', '2023-06-21', 'Calle Mayor 7, Córdoba',    FALSE),
(4, 'Andrés', 'Navarro Ortega', '45678901G', 'andres.navarro@correo.es', '600444555', '2024-02-10', 'Plaza España 3, Málaga',    TRUE),
(5, 'Elena',  'Díaz Romero',    '56789012B', 'elena.diaz@correo.es',     '600555666', '2024-09-30', NULL,                        FALSE);

-- ---------- Pedidos ----------
-- (id, fecha, precio_total, estado, direccion_envio, numero_seguimiento, cliente_id)
INSERT INTO pedidos (id, fecha, precio_total, estado, direccion_envio, numero_seguimiento, cliente_id) VALUES
(1, '2024-03-05',  84.98, 'ENTREGADO', 'Calle Sol 12, Sevilla',     'ES-TRK-000111', 1),
(2, '2024-04-12',  59.99, 'ENTREGADO', 'Av. de la Paz 45, Carmona', 'ES-TRK-000222', 2),
(3, '2024-05-20', 119.98, 'ENVIADO',   'Calle Mayor 7, Córdoba',    'ES-TRK-000333', 3),
(4, '2024-06-01',  69.98, 'PENDIENTE', 'Plaza España 3, Málaga',    NULL,            4),
(5, '2024-06-02',  29.99, 'CANCELADO', 'Calle Luna 22, Granada',    NULL,            5);

-- ---------- Pedido_Videojuego (ManyToMany) ----------
INSERT INTO pedido_videojuego (pedido_id, videojuego_id) VALUES
(1, 1), (1, 4),
(2, 2),
(3, 3), (3, 7),
(4, 6), (4, 10),
(5, 5);

-- ---------- Facturas (una por pedido; sin factura los pedidos pendiente y cancelado) ----------
INSERT INTO facturas (id, numero_factura, fecha_emision, importe_total, pagada, metodo_pago, pedido_id) VALUES
(1, 'F-2024-0001', '2024-03-05',  84.98, TRUE,  'Tarjeta',       1),
(2, 'F-2024-0002', '2024-04-12',  59.99, TRUE,  'PayPal',        2),
(3, 'F-2024-0003', '2024-05-20', 119.98, FALSE, NULL,            3);


-- Insertar datos de ejemplo para 'roles'
INSERT IGNORE INTO roles (id, name) VALUES
(1, 'ROLE_ADMIN'),
(2, 'ROLE_MANAGER'),
(3, 'ROLE_USER');
-- Insertar datos de ejemplo para 'users'. La contraseña de cada usuario es password
INSERT IGNORE INTO users (id, username, password, email, enabled, first_name, last_name, image, created_date, last_modified_date, last_password_change_date)
VALUES
(1, 'admin', '$2b$12$FVRijCavVZ7Qt15.CQssHe9m/6eLAdjAv0PiOKFIjMU161wApxzye', 'admin@gamestore.local',
true, 'Admin', 'User', '/images/admin.jpg', NOW(), NOW(), NOW()),
(2, 'manager', '$2b$12$FVRijCavVZ7Qt15.CQssHe9m/6eLAdjAv0PiOKFIjMU161wApxzye', 'manager@gamestore.local',
true, 'Manager', 'User', '/images/manager.jpg', NOW(), NOW(), NOW()),
(3, 'normal', '$2b$12$FVRijCavVZ7Qt15.CQssHe9m/6eLAdjAv0PiOKFIjMU161wApxzye', 'normal@gamestore.local',
true, 'Regular', 'User', '/images/user.jpg', NOW(), NOW(), NOW());
-- Asignar el rol de administrador al usuario con id 1
INSERT IGNORE INTO user_roles (user_id, role_id) VALUES
(1, 1);
-- Asignar el rol de gestor al usuario con id 2
INSERT IGNORE INTO user_roles (user_id, role_id) VALUES
(2, 2);
-- Asignar el rol de usuario normal al usuario con id 3
INSERT IGNORE INTO user_roles (user_id, role_id) VALUES
(3, 3);