package co.spring.angular.microservicios.servicio;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.spring.angular.microservicios.iservicio.IServicioServ;
import co.spring.angular.microservicios.persistencia.repositorio.ServicioRepo;

@Service
public class ServicioServ implements IServicioServ{

    @Autowired
    private ServicioRepo servicioRepo;

    @Override
    public List<Map<Object, Object>> darServicioPorHotel(String unIdHotel) {
        
        List<Map<Object,Object>> listaServicioPorHotel = new ArrayList<>();

        for (Object[] fila : servicioRepo.darServicioPorHotel(unIdHotel)) {
            
            Map<Object, Object> objetoMap = new HashMap<>();

            objetoMap.put("hotelNombre", (String)fila[0]);
            objetoMap.put("hotelServicio",(String)fila[1]);

            listaServicioPorHotel.add(objetoMap);

        }

        return listaServicioPorHotel;
    }

}
