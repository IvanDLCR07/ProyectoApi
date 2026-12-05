-- ============================================================
--  Trabajo Evaluación 1 · Optativa · API REST de proyectos
--  Script de datos de prueba - Videojuegos Reales (data.sql)
--  Motor: MySQL 8.x
-- ============================================================

USE proyectosdb;

-- ------------------------------------------------------------
--  1. Estados (status)
-- ------------------------------------------------------------
INSERT INTO status (status_id, status_name) VALUES
(1, 'Preproducción'),
(2, 'En desarrollo'),
(3, 'Acceso anticipado'),
(4, 'Lanzado'),
(5, 'Post-lanzamiento / DLC');

-- ------------------------------------------------------------
--  2. Tecnologías (technologies)
-- ------------------------------------------------------------
INSERT INTO technologies (tech_id, tech_name) VALUES
(1, 'Unity'),
(2, 'Unreal Engine 5'),
(3, 'C#'),
(4, 'C++'),
(5, 'Lua'),
(6, 'FMOD'),
(7, 'Vulkan'),
(8, 'HLSL / Shaders'),
(9, 'Divinity Engine'),
(10, 'Steamworks SDK');

-- ------------------------------------------------------------
--  3. Desarrolladores y creadores (developers)
-- ------------------------------------------------------------
INSERT INTO developers (dev_id, dev_name, dev_surname, email, linkedin_url, github_url) VALUES
(1, 'Ari', 'Gibson', 'ari.gibson@teamcherry.com.au', NULL, 'https://github.com'),
(2, 'William', 'Pellen', 'william.pellen@teamcherry.com.au', NULL, 'https://github.com'),
(3, 'Swen', 'Vincke', 'swen.vincke@larian.com', 'https://linkedin.com', 'https://github.com'),
(4, 'Greg', 'Kasavin', 'greg.kasavin@supergiantgames.com', 'https://linkedin.com', 'https://github.com'),
(5, 'Enrique', 'Cabeza', 'enrique.cabeza@thegamekitchen.com', 'https://linkedin.com', 'https://github.com'),
(6, 'Sebastian', 'Kalemba', 'sebastian.kalemba@cdprojektred.com', 'https://linkedin.com', 'https://github.com');

-- ------------------------------------------------------------
--  4. Videojuegos reales (projects)
-- ------------------------------------------------------------
INSERT INTO projects (project_id, project_name, description, start_date, end_date, repository_url, demo_url, picture, status_id) VALUES
(1, 'Hollow Knight', 'Aventura de acción clásica en 2D de estilo metroidvania ambientada en el vasto reino interconectado de Hallownest.', '2014-11-19', '2017-02-24', 'https://github.com', 'https://steampowered.com', 'https://steamstatic.com', 4),
(2, 'Baldur''s Gate 3', 'RPG táctico basado en Dungeons & Dragons con narrativa ramificada, combate por turnos y modo cooperativo.', '2017-06-01', '2023-08-03', NULL, 'https://steampowered.com', 'https://steamstatic.com', 5),
(3, 'Hades II', 'Secuela del roguelike de acción en la que Melinoë, princesa del Inframundo, se enfrenta a Cronos, el Titán del Tiempo.', '2021-02-01', '2025-09-25', 'https://github.com/hades2-modding', 'https://store.steampowered.com/app/1145350/Hades_II/', 'https://steamstatic.com', 4),
(4, 'Blasphemous', 'Juego de acción y plataformas punitivo ambientado en la tierra de Cvstodia, desarrollado por el estudio sevillano The Game Kitchen.', '2017-05-23', '2019-09-10', NULL, 'https://steampowered.com', 'https://steamstatic.com', 4),
(5, 'The Witcher IV', 'Nueva entrega de la saga RPG de mundo abierto de CD Projekt Red protagonizada por Ciri y desarrollada sobre Unreal Engine 5.', '2022-03-21', NULL, NULL, NULL, 'https://picsum.photos', 2);

-- ------------------------------------------------------------
--  5. Tecnologías usadas en cada juego (n:m)
-- ------------------------------------------------------------
INSERT INTO technologies_used_in_projects (technologies_tech_id, projects_project_id) VALUES
-- Hollow Knight: Unity, C#, FMOD, Steamworks SDK
(1, 1),
(3, 1),
(6, 1),
(10, 1),
-- Baldur's Gate 3: Divinity Engine, C++, FMOD, Vulkan, Steamworks SDK
(9, 2),
(4, 2),
(6, 2),
(7, 2),
(10, 2),
-- Hades II: C#, Lua, FMOD, Steamworks SDK
(3, 3),
(5, 3),
(6, 3),
(10, 3),
-- Blasphemous: Unity, C#, Steamworks SDK
(1, 4),
(3, 4),
(10, 4),
-- The Witcher IV: Unreal Engine 5, C++, HLSL / Shaders
(2, 5),
(4, 5),
(8, 5);

-- ------------------------------------------------------------
--  6. Creadores asignados a cada juego (n:m)
-- ------------------------------------------------------------
INSERT INTO developers_worked_on_projects (developers_dev_id, projects_project_id) VALUES
-- Hollow Knight: Ari Gibson y William Pellen
(1, 1),
(2, 1),
-- Baldur's Gate 3: Swen Vincke
(3, 2),
-- Hades II: Greg Kasavin
(4, 3),
-- Blasphemous: Enrique Cabeza
(5, 4),
-- The Witcher IV: Sebastian Kalemba
(6, 5);
