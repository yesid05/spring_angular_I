package co.spring.angular.microservicios.iservicio;

import java.util.List;
import java.util.Map;

public interface IHabitacionServ {

    List<Map<Object,Object>> buscarPorHotel(String unaFechaInicio,String unaFechaFin,long unId);

}
