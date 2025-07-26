package co.spring.angular.microservicios.iservicio;

import java.util.List;
import java.util.Map;

public interface ICriticaServ {

    List<Map<Object,Object>> darCriticaPorHotel(String idHotel);

}
