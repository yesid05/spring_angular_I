package co.spring.angular.microservicios.servicio;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import co.spring.angular.microservicios.iservicio.ICriticaServ;
import co.spring.angular.microservicios.iservicio.IHotelServ;
import co.spring.angular.microservicios.persistencia.bo.Hotel;
import co.spring.angular.microservicios.persistencia.bo.Imagen;
import co.spring.angular.microservicios.persistencia.repositorio.HotelRepo;

@Service
public class HotelServ implements IHotelServ{

    @Autowired
    private HotelRepo hotelRepo;

    @Autowired
    private ICriticaServ iCriticaServ;

    @Value("${server.url.img}")
    private String serverUrlImg;

    @Override
    public List<JSONObject> darHotelesDisponibles(String unaFechaInicio, String unaFechaFin, String unaCiudad, int unNumeroPasajero) {
        
        List<JSONObject> listaHotelesDisponibles = new ArrayList<>();

        for (Object[] fila : hotelRepo.darHotelesDisponibles(unaFechaInicio, unaFechaFin, unaCiudad, unNumeroPasajero)) {
            
            Map<Object, Object> objetoMap = new HashMap<>();

            objetoMap.put("hotelId", ((Number)fila[0]).longValue());
            objetoMap.put("hotelNombre", (String)fila[1]);
            objetoMap.put("hotelDescripcion", (String)fila[2]);
            objetoMap.put("hotelImagen", serverUrlImg+Imagen.URL_IMG+(String)fila[3]);
            objetoMap.put("hotelDireccion", (String)fila[4]);
            objetoMap.put("hotelCiudad", (String)fila[5]);
            objetoMap.put("hotelPrecio", ((Number)fila[6]).doubleValue());

            objetoMap.put("hotelCritica", iCriticaServ.darCriticaPorHotel(String.valueOf(((Number)fila[0]).longValue())));

            listaHotelesDisponibles.add(new JSONObject(objetoMap));

        }

        return listaHotelesDisponibles;
    }

    @Override
    public List<JSONObject> buscarPorNombre(String unNombre) {
        List<JSONObject> listaHotelesPorNombre = new ArrayList<>();

        for (Object[] fila : hotelRepo.darHotelPorNombre(unNombre)) {
            
            Map<Object,Object> objetoMap = new HashMap<>();

            objetoMap.put("hotelId", ((Number)fila[0]).longValue());
            objetoMap.put("hotelNombre", (String)fila[1]);
            objetoMap.put("hotelDescripcion", (String)fila[2]);
            objetoMap.put("hotelImagen", serverUrlImg+Imagen.URL_IMG+(String)fila[3]);
            objetoMap.put("hotelDireccion", (String)fila[4]);
            objetoMap.put("hotelCiudad", (String)fila[5]);
            objetoMap.put("hotelPrecio", ((Number)fila[6]).doubleValue());

            objetoMap.put("hotelCritica", iCriticaServ.darCriticaPorHotel(fila[0].toString()));

            listaHotelesPorNombre.add(new JSONObject(objetoMap));

        }

        return listaHotelesPorNombre;
    }

    @Override
    public Optional<Hotel> buscarPorId(long unId){
        return hotelRepo.findById(unId);
    }

    

}
