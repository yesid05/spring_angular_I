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
