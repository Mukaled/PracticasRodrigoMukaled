use EVENTOS_FP_FEE;

INSERT INTO tipos (ID_TIPO, nombre) VALUES
(1, 'Fútbol'),
(2, 'Carrera'),
(3, 'Pádel'),
(4, 'CrossFit'),
(5, 'Ciclismo'),
(6, 'Baloncesto'),
(7, 'Natación'),
(8, 'Triatlón'),
(9, 'Tenis'),
(10, 'Escalada'),
(11, 'Voley playa'),
(12, 'Obstáculos'),
(13, 'Senderismo'),
(14, 'Patinaje'),
(15, 'Rugby'),
(16, 'Judo'),
(17, 'Hockey'),
(18, 'Solidaria'),
(19, 'Esgrima'),
(20, 'Entrenamiento funcional');


INSERT INTO eventos (nombre, descripcion, fecha_inicio, unidad_duracion, duracion, direccion, aforo_maximo, estado, destacado, precio, id_tipo, fecha_alta) VALUES
('Torneo fútbol 7', 'Torneo de fútbol 7 para pasártelo en grande con tus mejores amigos', '2025-06-12', 'HORAS', 4, 'MADRID', 9, 'ACTIVO', 'S', 70, 1, '2025-06-10'),
('Maratón 10K', 'Carrera de maratón de 10 km en las calles de la ciudad, para todos los niveles', '2025-06-15', 'HORAS', 5, 'BARCELONA', 8, 'ACTIVO', 'N', 200, 2, '2025-06-12'),
('Torneo de pádel', 'Competición de pádel en parejas, con premios para los ganadores', '2025-06-20', 'HORAS', 3, 'VALENCIA', 7, 'ACTIVO', 'S', 50, 3, '2025-06-17'),
('Competencia de CrossFit', 'Evento para atletas de fuerza y resistencia', '2025-06-25', 'HORAS', 6, 'SEVILLA', 50, 'ACTIVO', 'S', 80, 4, '2025-06-18'),
('Ciclismo urbano', 'Ruta ciclista por toda la ciudad', '2025-06-30', 'HORAS', 3, 'ZARAGOZA', 100, 'ACTIVO', 'N', 20, 5, '2025-06-20'),
('Torneo de baloncesto 3x3', 'Competencia rápida en formato 3x3 con eliminación directa', '2025-07-03', 'HORAS', 4, 'MÁLAGA', 12, 'ACTIVO', 'S', 60, 6, '2025-06-22'),
('Clínica de natación', 'Entrenamiento intensivo con instructores profesionales', '2025-07-05', 'HORAS', 2, 'ALICANTE', 20, 'ACTIVO', 'S', 35, 7, '2025-06-23'),
('Triatlón Sprint', 'Competición de triatlón con natación, ciclismo y carrera', '2025-07-10', 'HORAS', 5, 'BILBAO', 50, 'ACTIVO', 'S', 100, 8, '2025-06-25'),
('Torneo de tenis', 'Campeonato regional de tenis individual', '2025-07-12', 'HORAS', 6, 'TOLEDO', 16, 'ACTIVO', 'S', 75, 9, '2025-06-26'),
('Campeonato de escalada', 'Competencia de escalada deportiva indoor', '2025-07-15', 'HORAS', 4, 'GRANADA', 30, 'ACTIVO', 'N', 40, 10, '2025-06-28'),
('Torneo de voley playa', 'Competición veraniega en la playa con equipos mixtos', '2025-07-20', 'HORAS', 4, 'CÁDIZ', 24, 'ACTIVO', 'S', 55, 11, '2025-07-01'),
('Carrera de obstáculos', 'Desafío extremo con obstáculos físicos', '2025-07-25', 'HORAS', 3, 'PAMPLONA', 80, 'ACTIVO', 'N', 90, 12, '2025-07-02'),
('Ruta de senderismo', 'Excursión guiada por paisajes naturales de montaña', '2025-07-28', 'HORAS', 5, 'LEÓN', 40, 'ACTIVO', 'S', 15, 13, '2025-07-03'),
('Competencia de patinaje', 'Pruebas de velocidad y estilo en patines', '2025-08-01', 'HORAS', 3, 'VALLADOLID', 30, 'ACTIVO', 'S', 25, 14, '2025-07-05'),
('Jornada de rugby', 'Partidos de exhibición y entrenamiento con clubes locales', '2025-08-03', 'HORAS', 6, 'GIJÓN', 60, 'ACTIVO', 'S', 70, 15, '2025-07-07'),
('Campeonato de judo', 'Competencia oficial de judo para todas las edades', '2025-08-05', 'HORAS', 5, 'BURGOS', 50, 'ACTIVO', 'S', 65, 16, '2025-07-08'),
('Torneo de hockey', 'Torneo relámpago de hockey sala con eliminatorias', '2025-08-07', 'HORAS', 4, 'OVIEDO', 16, 'ACTIVO', 'N', 45, 17, '2025-07-10'),
('Caminata solidaria', 'Marcha deportiva para recaudar fondos', '2025-08-10', 'HORAS', 3, 'LOGROÑO', 200, 'ACTIVO', 'S', 10, 18, '2025-07-11'),
('Torneo de esgrima', 'Duelo con florete y sable en formato eliminatorio', '2025-08-12', 'HORAS', 4, 'SANTANDER', 20, 'ACTIVO', 'N', 50, 19, '2025-07-13'),
('Entrenamiento funcional', 'Sesión intensiva al aire libre con entrenadores certificados', '2025-08-15', 'HORAS', 2, 'ALMERÍA', 30, 'ACTIVO', 'S', 20, 20, '2025-07-15');

