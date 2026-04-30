package co.spring.angular.microservicios.iservicio;

import java.util.List;

import co.spring.angular.microservicios.persistencia.bo.Imagen;

public interface IImagenServ {

    List<Imagen> buscarPorHotel(long id);

}
