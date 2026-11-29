-- phpMyAdmin SQL Dump
-- version 5.2.0
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 21-07-2022 a las 16:14:08
-- Versión del servidor: 10.4.24-MariaDB
-- Versión de PHP: 8.1.6

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `sistemaventa`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `clientes`
--

CREATE TABLE `clientes` (
  `id` int(11) NOT NULL,
  `dni` varchar(8) COLLATE utf8_spanish_ci NOT NULL,
  `nombre` varchar(180) COLLATE utf8_spanish_ci NOT NULL,
  `telefono` varchar(15) COLLATE utf8_spanish_ci NOT NULL,
  `direccion` varchar(255) COLLATE utf8_spanish_ci NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_spanish_ci;

--
-- Volcado de datos para la tabla `clientes`
--

INSERT INTO `clientes` (`id`, `dni`, `nombre`, `telefono`, `direccion`) VALUES
(1, '12345984', 'Angel ', '924878', 'Izaguirre'),
(2, '45638749', 'Renzo ', '910503442', 'Independencia'),
(3, '94176859', 'Daniel', '964164853', 'Los Olivos'),
(4, '43192353', 'Alex', '939773949', 'Puente Piedra'),
(5, '56542896', 'Luis', '951220049', 'Caqueta'),
(6, '69670719', 'Michael', '980317930', 'Comas'),
(7, '14073076', 'Brayan', '932073027', 'San Isidro'),
(8, '62003264', 'Yanira', '904634026', 'Miraflores'),
(9, '31007818', 'Sintia', '911420491', 'San Miguel'),
(10, '79985363', 'Paula', '911795775', 'Surco');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `config`
--

CREATE TABLE `config` (
  `id` int(11) NOT NULL,
  `ruc` int(15) NOT NULL,
  `nombre` varchar(255) COLLATE utf8_spanish_ci NOT NULL,
  `telefono` int(11) NOT NULL,
  `direccion` text COLLATE utf8_spanish_ci NOT NULL,
  `mensaje` varchar(255) COLLATE utf8_spanish_ci NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_spanish_ci;

--
-- Volcado de datos para la tabla `config`
--

INSERT INTO `config` (`id`, `ruc`, `nombre`, `telefono`, `direccion`, `mensaje`) VALUES
(1, 71347267, 'Mini Market Tambo', 925491523, 'Lima - Perú', 'Mini Market Tambo');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `detalle`
--

CREATE TABLE `detalle` (
  `id` int(11) NOT NULL,
  `id_pro` int(11) NOT NULL,
  `cantidad` int(11) NOT NULL,
  `precio` decimal(10,2) NOT NULL,
  `id_venta` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_spanish_ci;

--
-- Volcado de datos para la tabla `detalle`
--

INSERT INTO `detalle` (`id`, `id_pro`, `cantidad`, `precio`, `id_venta`) VALUES
(6, 62, 4, '2.10', 6),
(7, 64, 4, '2.50', 6);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `productos`
--

CREATE TABLE `productos` (
  `id` int(11) NOT NULL,
  `codigo` varchar(20) COLLATE utf8_spanish_ci NOT NULL,
  `nombre` text COLLATE utf8_spanish_ci NOT NULL,
  `proveedor` int(11) NOT NULL,
  `stock` int(11) NOT NULL,
  `precio` decimal(10,2) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_spanish_ci;

--
-- Volcado de datos para la tabla `productos`
--

INSERT INTO `productos` (`id`, `codigo`, `nombre`, `proveedor`, `stock`, `precio`) VALUES
(1, '164005627902', 'Gaseosa Coca Cola 1.5Lt', 1, 100, '6.80'),
(2, '191401450103', 'Gaseosa Coca Cola Sin Azucar 1.5 Lt', 1, 40, '6.80'),
(3, '685059242788', 'Gaseosa Coca Cola 300ml', 1, 35, '2.30'),
(4, '617425657715', 'Gaseosa Fanta 500 ml', 1, 50, '2.20'),
(5, '976583576015', 'Gaseosa Fanta Kola Inglesa 500 ml', 1, 50, '2.20'),
(6, '996339053752', 'Gaseosa Fanta Piña 500 ml', 1, 50, '2.20'),
(7, '622161508025', 'Gaseosa Sprite 500 ml', 1, 50, '2.20'),
(8, '280656285583', 'Gaseosa Inca Kola 1Lt', 1, 20, '2.95'),
(9, '974815247160', 'Gaseosa Inca Kola Sin Azucar 1Lt', 1, 20, '2.95'),
(10, '852564593869', 'Inca Kola Power 410ml', 1, 30, '2.50'),
(11, '240375150134', 'Gaseosa Guraná 1Lt', 2, 20, '3.60'),
(12, '568120125261', 'Agua San Mateo 600ml', 2, 40, '1.20'),
(13, '694083836767', 'Agua Tónica 2Lt', 2, 40, '7.90'),
(14, '328125317068', 'Helado Frio Rico Cappuccino', 4, 20, '4.60'),
(15, '270759965712', 'Helado Frio Rico Chocolate', 4, 20, '5.20'),
(16, '950004981410', 'Helado Frio Rico Vainilla', 4, 20, '4.90'),
(17, '128616959042', 'Helado Frio Rico Lúcuma', 4, 20, '4.60'),
(18, '213357539940', 'Helado Alaska Fresa', 4, 20, '2.50'),
(19, '638838888564', 'Helado Alaska Mango', 4, 20, '2.50'),
(20, '328502286877', 'Helado Alaska Maracuya', 4, 20, '2.50'),
(21, '292121670068', 'Helado Frio Rico Fresa', 4, 20, '4.60'),
(22, '575374237074', 'Helado Jet Lúcuma', 4, 20, '2.20'),
(23, '159540813974', 'Helado Jet Vainilla', 4, 20, '2.20'),
(24, '491888344939', 'Helado Morochas', 4, 20, '3.50'),
(25, '942903844359', 'Helado Peziduri Beso de Moza', 4, 10, '21.90'),
(26, '442706477408', 'Helado Peziduri Chocochips', 4, 10, '11.50'),
(27, '984955426770', 'Helado Peziduri Morochas', 4, 10, '21.90'),
(28, '144451745832', 'Helado Peziduri Princesa', 4, 10, '21.90'),
(29, '222159345028', 'Helado Peziduri Sublime', 4, 10, '21.90'),
(30, '892194387967', 'Helado Peziduri Tricolor', 4, 10, '11.50'),
(31, '339588883099', 'Helado Peziduri Vainilla', 4, 10, '11.50'),
(32, '424195819999', 'Sublime Clásico 30g', 5, 60, '1.90'),
(33, '834474269625', 'Sublime Galleta 30g', 5, 60, '2.10'),
(34, '349040876608', 'Sublime Blanco 30g', 5, 60, '2.40'),
(35, '566816945513', 'Galleta Morochas ', 5, 60, '1.70'),
(36, '120059548458', 'Galleta Soda', 6, 30, '4.50'),
(37, '220677668880', 'Barquillo Obsesión', 7, 54, '1.20'),
(38, '456136147491', 'Caja de Beso de Moza', 5, 15, '13.60'),
(39, '800976479332', 'Bizcocho Chocman Black', 7, 72, '1.50'),
(40, '515201922971', 'Cañonazo', 7, 90, '1.20'),
(41, '323307764995', 'Chocolate Princesa', 5, 50, '1.90'),
(42, '884085761661', 'Cholate KI Kat', 5, 40, '2.95'),
(43, '761020089824', 'Cholate Lentejas', 5, 60, '1.60'),
(44, '915563657459', 'Cholate Triangulo', 5, 40, '2.10'),
(45, '323307764995', 'Chocolate Princesa Fresa', 5, 50, '2.30'),
(46, '388348953565', 'Chocolate Princesa Menta', 5, 50, '2.30'),
(47, '631493960506', 'Chocolate Sublime Almendra', 5, 50, '2.40'),
(48, '915563657459', 'Cholate Vizzio', 7, 60, '1.90'),
(49, '822407959261', 'Papas Lays Clásicas', 3, 20, '6.20'),
(50, '352021008636', 'Papas Lays Ondas Natural', 3, 20, '6.20'),
(51, '885419143083', 'Papas Lays Crema y Especias', 3, 20, '6.20'),
(52, '361591081367', 'Papas Lays Ondas Picante', 3, 20, '6.20'),
(53, '131432960834', 'Papas Lays Artesanas', 3, 20, '7.90'),
(54, '908524631568', 'Bebida Láctea Shake capuccino', 8, 20, '3.30'),
(55, '515603432058', 'Bebida Láctea Shake Chocolate', 8, 20, '3.30'),
(56, '680438218265', 'Leche Chocolatada', 8, 18, '1.60'),
(57, '375618786830', 'Yogurt Battimix Vainilla', 8, 20, '4.20'),
(58, '623016568179', 'Yogurt Fresa', 8, 24, '7.50'),
(59, '609278956613', 'Yogurt Durazno', 8, 24, '7.50'),
(60, '620802070618', 'Yogurt Vainilla', 8, 24, '7.50'),
(61, '969251951294', 'Brownie Chocolate y Café', 9, 30, '2.50'),
(62, '868040218203', 'Brownie Extreme', 9, 26, '2.10'),
(63, '628004825254', 'Brownie Fudge con Castañas', 9, 30, '2.50'),
(64, '671665458147', 'Brownie Marmoleado con Castañas', 9, 26, '2.50'),
(65, '997966232615', 'Chocotón ', 4, 12, '4.20'),
(66, '582276124972', 'Cigarro Kent Fresh 10und', 10, 80, '8.20'),
(67, '192136697657', 'Cigarro Lucky Strike 10und', 10, 80, '8.20'),
(68, '122315451363', 'Cigarro Lucky Strike C&R 10und', 10, 80, '10.20'),
(69, '928832797751', 'Cigarro Lucky Strike Crush 10und', 10, 80, '10.30'),
(70, '965537813491', 'Cigarro Lucky Strike Energy 10und', 10, 80, '10.20');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `proveedor`
--

CREATE TABLE `proveedor` (
  `id` int(11) NOT NULL,
  `ruc` varchar(15) COLLATE utf8_spanish_ci NOT NULL,
  `nombre` varchar(255) COLLATE utf8_spanish_ci NOT NULL,
  `telefono` varchar(15) COLLATE utf8_spanish_ci NOT NULL,
  `direccion` varchar(255) COLLATE utf8_spanish_ci NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_spanish_ci;

--
-- Volcado de datos para la tabla `proveedor`
--

INSERT INTO `proveedor` (`id`, `ruc`, `nombre`, `telefono`, `direccion`) VALUES
(1, '255129 ', 'Coca Cola Perú', '(01) 4114211', 'Surquillo '),
(2, '644916', 'Backus', '984686230', 'Ate '),
(3, '253141', 'Lays', '900134164', 'Santa Anita '),
(4, '748916', 'Donofrio', '977 416 393', 'Cercado de Lima'),
(5, '361808 ', 'Nestlé', '965724073', 'Cercado de Lima '),
(6, '928192', 'San Jorge', '(01) 2247546', 'La Victoria'),
(7, '590996', 'Molitalia', '938979972', 'Los Olivos'),
(8, '688830', 'Grupo Gloria', '965724073', 'La Victoria'),
(9, '536194 ', 'Gustozzi', '(01) 4481121', 'Cercado de Lima'),
(10, '727291', 'Bat Perú', ' (01) 3153251', 'Ate');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `usuarios`
--

CREATE TABLE `usuarios` (
  `id` int(11) NOT NULL,
  `nombre` varchar(200) COLLATE utf8_spanish_ci NOT NULL,
  `correo` varchar(200) COLLATE utf8_spanish_ci NOT NULL,
  `pass` varchar(50) COLLATE utf8_spanish_ci NOT NULL,
  `rol` varchar(20) COLLATE utf8_spanish_ci NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_spanish_ci;

--
-- Volcado de datos para la tabla `usuarios`
--

INSERT INTO `usuarios` (`id`, `nombre`, `correo`, `pass`, `rol`) VALUES
(4, 'Maicol', 'maicol@gmail.com', '70883009', 'Administrador'),
(5, 'Yanira', 'yanira@gmail.com', '123456', 'Administrador'),
(7, 'Jose Luis', 'jose@gmail.com', '123456', 'Administrador'),
(8, 'Renzo', 'renzo@gmail.com', '123456', 'Administrador'),
(9, 'Brayan', 'brayan@gmail.com', '123456', 'Administrador'),
(10, 'Administrador', 'admin', '123456', 'Administrador');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `ventas`
--

CREATE TABLE `ventas` (
  `id` int(11) NOT NULL,
  `cliente` int(11) NOT NULL,
  `vendedor` varchar(60) COLLATE utf8_spanish_ci NOT NULL,
  `total` decimal(10,2) NOT NULL,
  `fecha` varchar(20) COLLATE utf8_spanish_ci NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_spanish_ci;

--
-- Volcado de datos para la tabla `ventas`
--

INSERT INTO `ventas` (`id`, `cliente`, `vendedor`, `total`, `fecha`) VALUES
(4, 1, 'Angel Sifuentes', '15000.00', '25/07/2021'),
(5, 1, 'Angel Sifuentes', '1.00', '11/07/2022'),
(6, 5, 'Maicol', '18.40', '19/07/2022');

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `clientes`
--
ALTER TABLE `clientes`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `config`
--
ALTER TABLE `config`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `detalle`
--
ALTER TABLE `detalle`
  ADD PRIMARY KEY (`id`),
  ADD KEY `id_venta` (`id_venta`),
  ADD KEY `id_pro` (`id_pro`);

--
-- Indices de la tabla `productos`
--
ALTER TABLE `productos`
  ADD PRIMARY KEY (`id`),
  ADD KEY `proveedor` (`proveedor`);

--
-- Indices de la tabla `proveedor`
--
ALTER TABLE `proveedor`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `usuarios`
--
ALTER TABLE `usuarios`
  ADD PRIMARY KEY (`id`);

--
-- Indices de la tabla `ventas`
--
ALTER TABLE `ventas`
  ADD PRIMARY KEY (`id`),
  ADD KEY `cliente` (`cliente`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `clientes`
--
ALTER TABLE `clientes`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- AUTO_INCREMENT de la tabla `config`
--
ALTER TABLE `config`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT de la tabla `detalle`
--
ALTER TABLE `detalle`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT de la tabla `productos`
--
ALTER TABLE `productos`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=73;

--
-- AUTO_INCREMENT de la tabla `proveedor`
--
ALTER TABLE `proveedor`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=12;

--
-- AUTO_INCREMENT de la tabla `usuarios`
--
ALTER TABLE `usuarios`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- AUTO_INCREMENT de la tabla `ventas`
--
ALTER TABLE `ventas`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=7;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `detalle`
--
ALTER TABLE `detalle`
  ADD CONSTRAINT `detalle_ibfk_1` FOREIGN KEY (`id_pro`) REFERENCES `productos` (`id`) ON DELETE CASCADE ON UPDATE CASCADE,
  ADD CONSTRAINT `detalle_ibfk_2` FOREIGN KEY (`id_venta`) REFERENCES `ventas` (`id`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Filtros para la tabla `productos`
--
ALTER TABLE `productos`
  ADD CONSTRAINT `productos_ibfk_1` FOREIGN KEY (`proveedor`) REFERENCES `proveedor` (`id`) ON DELETE CASCADE ON UPDATE CASCADE;

--
-- Filtros para la tabla `ventas`
--
ALTER TABLE `ventas`
  ADD CONSTRAINT `ventas_ibfk_1` FOREIGN KEY (`cliente`) REFERENCES `clientes` (`id`) ON DELETE CASCADE ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
