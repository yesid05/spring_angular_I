package co.spring.angular.microservicios.servicio;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.spring.angular.microservicios.iservicio.IHabitacionServ;
import co.spring.angular.microservicios.persistencia.repositorio.HabitacionRepo;

@Service
public class HabitacionServ implements IHabitacionServ{

    @Autowired
    private HabitacionRepo habitacionRepo;

    @Override
    public List<JSONObject> buscarPorHotel(String unaFechaInicio,String unaFechaFin,long unId) {
        
        List<JSONObject> listaPorHotel = new ArrayList<>();

        for (Object[] fila : habitacionRepo.darHabitacionesPorHotel(unaFechaInicio,unaFechaFin,unId)) {
            
            Map<Object,Object> objetoMap = new HashMap<>();

            objetoMap.put("id", ((Number)fila[0]).longValue());
            objetoMap.put("numero", (String)fila[1]);
            objetoMap.put("descripcion", (String)fila[2]);
            objetoMap.put("numeroPasajero", ((Number)fila[3]).intValue());
            objetoMap.put("precio",((Number)fila[4]).doubleValue());
            objetoMap.put("ocupada", (((Number)fila[5]).intValue() > 0 ? true : false));

            listaPorHotel.add(new JSONObject(objetoMap));

        }

        return listaPorHotel;

    }

}
