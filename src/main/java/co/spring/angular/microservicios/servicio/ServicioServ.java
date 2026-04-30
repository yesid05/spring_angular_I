package co.spring.angular.microservicios.servicio;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

import org.json.JSONArray;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.spring.angular.microservicios.iservicio.IServicioServ;
import co.spring.angular.microservicios.persistencia.bo.Hotel;
import co.spring.angular.microservicios.persistencia.bo.Servicio;
import co.spring.angular.microservicios.persistencia.repositorio.ServicioRepo;

@Service
public class ServicioServ implements IServicioServ{

    @Autowired
    private ServicioRepo servicioRepo;

    @Override
    public JSONArray darServicioPorHotel(String unIdHotel) {

        Map<Long,Hotel> mapHotel = new LinkedHashMap<>();

        for (Object[] fila : servicioRepo.darServicioPorHotel(unIdHotel)) {

            Long idHotel = ((Number)fila[0]).longValue();
            String unNombre = (String)fila[1];
            Long idServicio = ((Number)fila[2]).longValue();
            String unServicio = (String)fila[3];

            Hotel h = new Hotel();
            h.setId(idHotel);
            h.setNombre(unNombre);
            h.setServicios(new ArrayList<>());

            Hotel unHotel = mapHotel.getOrDefault(idHotel, h);

            Servicio s = new Servicio();
            s.setId(idServicio);
            s.setNombre(unServicio);

            unHotel.getServicios().add(s);

            mapHotel.put(idHotel, unHotel);

        }

        return new JSONArray(mapHotel.values());

    }

}
