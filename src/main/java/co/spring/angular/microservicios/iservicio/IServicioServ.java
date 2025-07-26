package co.spring.angular.microservicios.iservicio;

import java.util.List;
import java.util.Map;

public interface IServicioServ {

    List<Map<Object, Object>> darServicioPorHotel(String unIdHotel);

}
