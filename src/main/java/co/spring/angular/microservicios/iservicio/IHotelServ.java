package co.spring.angular.microservicios.iservicio;

import java.util.List;
import java.util.Optional;

import org.json.JSONObject;

import co.spring.angular.microservicios.persistencia.bo.Hotel;

public interface IHotelServ {

    List<JSONObject> darHotelesDisponibles(String unaFechaInicio, String unaFechaFin, String unaCiudad, int unNumeroPasajero);

    Optional<Hotel> buscarPorId(long unId);

    List<JSONObject> buscarPorNombre(String unNombre);
}
