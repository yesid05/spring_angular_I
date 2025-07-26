package co.spring.angular.microservicios.iservicio;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import co.spring.angular.microservicios.persistencia.bo.Hotel;

public interface IHotelServ {

    List<Map<Object, Object>> darHotelesDisponibles(String unaFechaInicio, String unaFechaFin, String unaCiudad, int unNumeroPasajero);

    Optional<Hotel> buscarPorId(long unId);

    List<Map<Object,Object>> buscarPorNombre(String unNombre);
}
