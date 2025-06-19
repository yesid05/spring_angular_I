CREATE TABLE servicio(
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(200)
) ENGINE = INNODB DEFAULT CHARSET = utf8; 

CREATE TABLE pais(
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100)
) ENGINE = INNODB DEFAULT CHARSET = utf8;

CREATE TABLE critica(
    id INT AUTO_INCREMENT PRIMARY KEY,
    calificacion DECIMAL(3, 0),
    descripcion VARCHAR(100)
) ENGINE = INNODB DEFAULT CHARSET = utf8;

CREATE TABLE habitacion(
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_hotel INT,
    numero VARCHAR(4),
    descripcion VARCHAR(200),
    numero_pasajero INT,
    precio DECIMAL(9, 2)
) ENGINE = INNODB DEFAULT CHARSET = utf8;

CREATE TABLE imagen(
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_hotel INT,
    ruta VARCHAR(500),
    principal BOOLEAN
) ENGINE = INNODB DEFAULT CHARSET = utf8;

CREATE TABLE ciudad(
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_pais INT,
    nombre VARCHAR(100)
) ENGINE = INNODB DEFAULT CHARSET = utf8;

CREATE TABLE direccion(
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_ciudad INT,
    calle VARCHAR(100),
    numero INT
) ENGINE = INNODB DEFAULT CHARSET = utf8;

CREATE TABLE reserva(
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_habitacion INT,
    fecha_ingreso DATE,
    fecha_salida DATE
) ENGINE = INNODB DEFAULT CHARSET = utf8;

CREATE TABLE hotel(
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_direccion INT,
    nombre VARCHAR(200),
    descripcion VARCHAR(500)
) ENGINE = INNODB DEFAULT CHARSET = utf8;

CREATE TABLE hotel_tiene_servicio(
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_hotel INT,
    id_servicio INT
) ENGINE = INNODB DEFAULT CHARSET = utf8;

CREATE TABLE hotel_tiene_critica(
    id INT AUTO_INCREMENT PRIMARY KEY,
    id_hotel INT,
    id_critica INT
) ENGINE = INNODB DEFAULT CHARSET = utf8;

ALTER TABLE
    ciudad ADD CONSTRAINT fk_ciudad_id_pais FOREIGN KEY(id_pais) REFERENCES pais(id);

ALTER TABLE
    direccion ADD CONSTRAINT fk_direccion_id_ciudad FOREIGN KEY(id_ciudad) REFERENCES ciudad(id);

ALTER TABLE
    reserva ADD CONSTRAINT fk_reserva_id_habitacion FOREIGN KEY(id_habitacion) REFERENCES habitacion(id);

ALTER TABLE
    imagen ADD CONSTRAINT fk_imagen_id_hotel FOREIGN KEY(id_hotel) REFERENCES hotel (id);

ALTER TABLE
    habitacion ADD CONSTRAINT fk_habitacion_id_hotel FOREIGN KEY(id_hotel) REFERENCES hotel (id);

ALTER TABLE
    hotel_tiene_servicio ADD CONSTRAINT fk_hotel_tiene_servicio_id_hotel FOREIGN KEY(id_hotel) REFERENCES hotel (id);
ALTER TABLE
    hotel_tiene_servicio ADD CONSTRAINT fk_hotel_tiene_servicio_id_servicio FOREIGN KEY(id_servicio) REFERENCES servicio (id);

ALTER TABLE
    hotel_tiene_critica ADD CONSTRAINT fk_hotel_tiene_critica_id_hotel FOREIGN KEY(id_hotel) REFERENCES hotel (id);
ALTER TABLE
    hotel_tiene_critica ADD CONSTRAINT fk_hotel_tiene_critica_id_critica FOREIGN KEY(id_critica) REFERENCES critica (id);

ALTER TABLE
    hotel ADD CONSTRAINT fk_hotel_id_direccion FOREIGN KEY(id_direccion) REFERENCES direccion (id);

/* insertar en la tabala pais */
INSERT INTO pais (nombre) VALUES ('Colombia');
INSERT INTO pais (nombre) VALUES ('Mexico');

/* insertar en la tabala ciudad */
INSERT INTO ciudad (id_pais,nombre) VALUES (1,'Bogotá');
INSERT INTO ciudad (id_pais,nombre) VALUES (1,'Medellín');

/* insertar en la tabala dirección */
INSERT INTO direccion (id_ciudad,calle,numero) VALUES (1,'Cra. 3D',58);
INSERT INTO direccion (id_ciudad,calle,numero) VALUES (1,'Carrera 44',22);
INSERT INTO direccion (id_ciudad,calle,numero) VALUES (2,'Carrera 76',30);

/* insertar en la tabala critica */
INSERT INTO critica (calificacion,descripcion) VALUES (1,'Puntuación');
INSERT INTO critica (calificacion,descripcion) VALUES (2,'Puntuación');
INSERT INTO critica (calificacion,descripcion) VALUES (3,'Puntuación');
INSERT INTO critica (calificacion,descripcion) VALUES (4,'Puntuación');
INSERT INTO critica (calificacion,descripcion) VALUES (5,'Puntuación');
INSERT INTO critica (calificacion,descripcion) VALUES (6,'Agradable');
INSERT INTO critica (calificacion,descripcion) VALUES (7,'Bien');
INSERT INTO critica (calificacion,descripcion) VALUES (8,'Muy bien');
INSERT INTO critica (calificacion,descripcion) VALUES (9,'Fantástico');
INSERT INTO critica (calificacion,descripcion) VALUES (10,'Excepcional');


/* insertar en la tabala servicio */
INSERT INTO servicio (nombre) VALUES ('WiFi gratis');
INSERT INTO servicio (nombre) VALUES ('Parking gratis');
INSERT INTO servicio (nombre) VALUES ('Habitaciones familiares');
INSERT INTO servicio (nombre) VALUES ('Servicio de habitaciones');
INSERT INTO servicio (nombre) VALUES ('Servicio de limpieza diario');
INSERT INTO servicio (nombre) VALUES ('Muy buen desayuno');

/* insertar en la tabala hotel */
INSERT INTO hotel (id_direccion,nombre,descripcion) VALUES (1,'Hotel Juliette Bogota','Estos apartamentos de estilo urbano se encuentran en el barrio de Chapinero Alto, a solo 20 minutos en coche de los locales de ocio y restaurantes del Parque de la 93. Disponen de conexión Wi-Fi gratuita y TV de pantalla plana. Hay aparcamiento privado gratuito.\nEl Hotel Juliette Bogota presenta una decoración contemporánea con muebles de madera oscura, camas grandes, sofás de cuero y TV vía satélite. Hay alfombras tonificadas y velas.');
INSERT INTO hotel (id_direccion,nombre,descripcion) VALUES (2,'Hotel Embajada Real','Alberga un restaurante a la carta. El Hotel Embajada Real se encuentra en Bogotá. Ofrece un desayuno americano y conexión Wi-Fi gratuita.\nLas habitaciones son modernas y cuentan con TV de pantalla plana por cable, armario y baño privado con ducha y aseo.\nEl Hotel Embajada Real está a menos de 500 metros del centro de convenciones Corferias y a 15 minutos en coche del centro histórico de Bogotá y del popular barrio de Candelaria. El aeropuerto internacional El Dorado está a 7 km.');
INSERT INTO hotel (id_direccion,nombre,descripcion) VALUES (3,'Kyux Studios by Jalo - Laureles','Kyux Studios by Jalo - Laureles está en Medellín, a 7 km de Parque El Poblado, el alojamiento está a unos 7,6 km de Parque Lleras, a 6 min a pie de Segundo Parque Laureles y a 3,8 km de Plaza de Toros La Macarena.\nEl personal de recepción habla tanto inglés como español y está dispuesto a ayudar en cualquier momento.\nParque Explora está a 7,2 km del alojamiento, y Parque de las Aguas está a 32 km. El aeropuerto (Aeropuerto Olaya Herrera) está a 2 km.');

/* insertar en la tabala habitacion */
INSERT INTO habitacion (id_hotel,numero,descripcion,numero_pasajero,precio) VALUES (1,'101','Habitación con cama doble',1,151480);
INSERT INTO habitacion (id_hotel,numero,descripcion,numero_pasajero,precio) VALUES (1,'102','Habitación con cama doble',2,168300);
INSERT INTO habitacion (id_hotel,numero,descripcion,numero_pasajero,precio) VALUES (1,'201','Habitación con 1 cama doble y 1 cama sencilla',3,145360);
INSERT INTO habitacion (id_hotel,numero,descripcion,numero_pasajero,precio) VALUES (1,'202','Habitación con 1 cama doble y 2 cama sencilla',4,208080);

INSERT INTO habitacion (id_hotel,numero,descripcion,numero_pasajero,precio) VALUES (2,'101','Habitación con cama doble',1,151480);
INSERT INTO habitacion (id_hotel,numero,descripcion,numero_pasajero,precio) VALUES (2,'102','Habitación con cama doble',2,168300);
INSERT INTO habitacion (id_hotel,numero,descripcion,numero_pasajero,precio) VALUES (2,'201','Habitación con 1 cama doble y 1 cama sencilla',3,145360);
INSERT INTO habitacion (id_hotel,numero,descripcion,numero_pasajero,precio) VALUES (2,'202','Habitación con 1 cama doble y 2 cama sencilla',4,208080);

INSERT INTO habitacion (id_hotel,numero,descripcion,numero_pasajero,precio) VALUES (3,'101','Habitación con cama doble',1,151480);
INSERT INTO habitacion (id_hotel,numero,descripcion,numero_pasajero,precio) VALUES (3,'102','Habitación con cama doble',2,168300);
INSERT INTO habitacion (id_hotel,numero,descripcion,numero_pasajero,precio) VALUES (3,'201','Habitación con 1 cama doble y 1 cama sencilla',3,145360);

/* insertar en la tabala reserva */
INSERT INTO reserva (id_habitacion,fecha_ingreso,fecha_salida) VALUES (1,'2024-06-12','2024-06-14');
INSERT INTO reserva (id_habitacion,fecha_ingreso,fecha_salida) VALUES (2,'2024-06-13','2024-06-14');
INSERT INTO reserva (id_habitacion,fecha_ingreso,fecha_salida) VALUES (3,'2024-06-11','2024-06-12');

/* insertar en la tabala hotel tiene critica*/
INSERT INTO hotel_tiene_critica (id_hotel,id_critica) VALUES (1,1);
INSERT INTO hotel_tiene_critica (id_hotel,id_critica) VALUES (2,3);
INSERT INTO hotel_tiene_critica (id_hotel,id_critica) VALUES (3,2);

/* insertar en la tabla hotel tiene servicio */
INSERT INTO hotel_tiene_servicio (id_hotel,id_servicio) VALUES (1,1);
INSERT INTO hotel_tiene_servicio (id_hotel,id_servicio) VALUES (1,2);
INSERT INTO hotel_tiene_servicio (id_hotel,id_servicio) VALUES (1,3);
INSERT INTO hotel_tiene_servicio (id_hotel,id_servicio) VALUES (1,4);
INSERT INTO hotel_tiene_servicio (id_hotel,id_servicio) VALUES (1,5);
INSERT INTO hotel_tiene_servicio (id_hotel,id_servicio) VALUES (1,6);

INSERT INTO hotel_tiene_servicio (id_hotel,id_servicio) VALUES (2,1);
INSERT INTO hotel_tiene_servicio (id_hotel,id_servicio) VALUES (2,2);
INSERT INTO hotel_tiene_servicio (id_hotel,id_servicio) VALUES (2,3);
INSERT INTO hotel_tiene_servicio (id_hotel,id_servicio) VALUES (2,4);
INSERT INTO hotel_tiene_servicio (id_hotel,id_servicio) VALUES (2,5);
INSERT INTO hotel_tiene_servicio (id_hotel,id_servicio) VALUES (2,6);

INSERT INTO hotel_tiene_servicio (id_hotel,id_servicio) VALUES (3,1);
INSERT INTO hotel_tiene_servicio (id_hotel,id_servicio) VALUES (3,2);
INSERT INTO hotel_tiene_servicio (id_hotel,id_servicio) VALUES (3,3);
INSERT INTO hotel_tiene_servicio (id_hotel,id_servicio) VALUES (3,4);
INSERT INTO hotel_tiene_servicio (id_hotel,id_servicio) VALUES (3,5);

/* insertar en la tabla imagen */
INSERT INTO imagen (id_hotel,ruta,principal) VALUES (1,'hotel-juliette-bogota-1.jpg',1);
INSERT INTO imagen (id_hotel,ruta,principal) VALUES (1,'hotel-juliette-bogota-2.jpg',0);
INSERT INTO imagen (id_hotel,ruta,principal) VALUES (1,'hotel-juliette-bogota-3.jpg',0);
INSERT INTO imagen (id_hotel,ruta,principal) VALUES (1,'hotel-juliette-bogota-4.jpg',0);

INSERT INTO imagen (id_hotel,ruta,principal) VALUES (2,'hotel-enbajada-real-1.jpg',1);
INSERT INTO imagen (id_hotel,ruta,principal) VALUES (2,'hotel-enbajada-real-2.jpg',0);
INSERT INTO imagen (id_hotel,ruta,principal) VALUES (2,'hotel-enbajada-real-3.jpg',0);
INSERT INTO imagen (id_hotel,ruta,principal) VALUES (2,'hotel-enbajada-real-4.jpg',0);

INSERT INTO imagen (id_hotel,ruta,principal) VALUES (3,'kyux-1.jpg',1);
INSERT INTO imagen (id_hotel,ruta,principal) VALUES (3,'kyux-2.jpg',0);
INSERT INTO imagen (id_hotel,ruta,principal) VALUES (3,'kyux-3.jpg',0);
INSERT INTO imagen (id_hotel,ruta,principal) VALUES (3,'kyux-4.jpg',0);
