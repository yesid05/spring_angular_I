package co.spring.angular.microservicios.controlador;

import java.util.List;

import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.spring.angular.microservicios.iservicio.IHabitacionServ;
import co.spring.angular.microservicios.iservicio.IHotelServ;
import co.spring.angular.microservicios.iservicio.IImagenServ;
import co.spring.angular.microservicios.persistencia.bo.Hotel;
import co.spring.angular.microservicios.persistencia.bo.Imagen;
import co.spring.angular.microservicios.validador.HotelDisponibe;
import co.spring.angular.microservicios.validador.HotelHabitacion;
import co.spring.angular.microservicios.validador.HotelNombre;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;

@CrossOrigin(origins = {"http://angular:4200","http://localhost:4200"})
@RestController
@RequestMapping(path = "/api/hotel")
public class HotelCtrl {

    private static final Logger logger = LoggerFactory.getLogger(HotelCtrl.class);

    @Autowired
    private IHotelServ iHotelServ;

    @Autowired
    private IImagenServ iImagenServ;

    @Autowired
    private IHabitacionServ iHabitacionServ;
    
    @PostMapping(path = "/",
        consumes = MediaType.APPLICATION_JSON_VALUE,
        produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<?> darDisponibles(@RequestBody HotelDisponibe unHotelDisponible){
        
        logger.info("Hotel - Dar disponibles: "+unHotelDisponible);

        try {
            List<JSONObject> listaHotelesDisponibles = iHotelServ.darHotelesDisponibles(unHotelDisponible.getFechaInicio(), unHotelDisponible.getFechaFin(),unHotelDisponible.getUnaCiudad(),unHotelDisponible.getUnNumeroPasajero());
                
            if(listaHotelesDisponibles.isEmpty())
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            return ResponseEntity.ok(listaHotelesDisponibles.toString());
            
        } catch (Exception e) {
            
            logger.error("Hotel - Dar disponibles: ", e);

            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);

        }
        

    }

    @GetMapping("/{id}")    
    public ResponseEntity<Hotel> darPorId(@PathVariable long id){

        logger.info("Hotel - Dar por id: "+id);

        try {

            if(iHotelServ.buscarPorId(id).isPresent())
                return ResponseEntity.ok(iHotelServ.buscarPorId(id).get());
            else
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);

        } catch (Exception e) {
            
            logger.error("Hotel - Dar por id: ", e);

            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);

        }
        

    }

    @GetMapping("/{id}/imagenes")
    public ResponseEntity<List<Imagen>> darImagenes(@PathVariable long id) {

        logger.info("Hotel - Dar imagenes: "+id);

        try {

            List<Imagen> unaListaDeImagenes = iImagenServ.buscarPorHotel(id);

            if(unaListaDeImagenes.isEmpty())
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            return ResponseEntity.ok(unaListaDeImagenes);
            
        } catch (Exception e) {

            logger.error("Hotel - Dar imagenes: ", e);

            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);

        }

        
        
    }

    @PostMapping(path = "/{id}/habitaciones", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> darHabitaciones(@RequestBody HotelHabitacion unHotelHabitacion) {

        logger.info("Hotel - Dar habitaciones: "+unHotelHabitacion);

        try {
            
            List<JSONObject> listaHabitacion = iHabitacionServ.buscarPorHotel(unHotelHabitacion.getFechaInicio(), unHotelHabitacion.getFechaFin(), unHotelHabitacion.getId());

            if(listaHabitacion.isEmpty())
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);

            return ResponseEntity.ok(listaHabitacion.toString());

        } catch (Exception e) {

            logger.error("Hotel - Dar habitaciones: ", e);

            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
        
        

    }

    @PostMapping( path = "/nombre", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> darPorNombre(@RequestBody HotelNombre unHotelNombre) {

        logger.info("Hotel - Dar por nombre: "+unHotelNombre);

        try {
            
            List<JSONObject> listaHotelesPorNombre = iHotelServ.buscarPorNombre(unHotelNombre.getNombre());

            if(listaHotelesPorNombre.isEmpty())
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            
            return ResponseEntity.ok(listaHotelesPorNombre.toString());

        } catch (Exception e) {

            logger.error("Hotel - Dar por nombre: "+e);

            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
            
        }
        
        
    }
    
    
    
}
