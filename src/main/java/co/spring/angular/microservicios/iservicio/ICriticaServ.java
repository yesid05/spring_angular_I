package co.spring.angular.microservicios.iservicio;

import java.util.List;

import org.json.JSONObject;

public interface ICriticaServ {

    List<JSONObject> darCriticaPorHotel(String idHotel);

}
