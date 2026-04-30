package co.spring.angular.microservicios.servicio;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.spring.angular.microservicios.iservicio.ICriticaServ;
import co.spring.angular.microservicios.persistencia.repositorio.CriticaRepo;

@Service
public class CriticaServ implements ICriticaServ{

    @Autowired
    private CriticaRepo criticaRepo;

    @Override
    public List<JSONObject> darCriticaPorHotel(String unIdHotel) {
        
        List<JSONObject> listaCriticaPorHotel = new ArrayList<>();

        for (Object[] fila : criticaRepo.darCriticaPorHotel(unIdHotel)) {
            
            Map<Object, Object> objetoMap = new HashMap<>();

            objetoMap.put("hotelCalificacion", (Double)fila[0]);
            objetoMap.put("hotelDescripcion",(String)fila[1]);

            listaCriticaPorHotel.add(new JSONObject(objetoMap));

        }

        return listaCriticaPorHotel;
    }

}
