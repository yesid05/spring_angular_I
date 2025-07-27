package co.spring.angular.microservicios.iservicio;

import java.util.List;

import org.json.JSONObject;

public interface IHabitacionServ {

    List<JSONObject> buscarPorHotel(String unaFechaInicio,String unaFechaFin,long unId);

}
