package co.spring.angular.microservicios.controlador;

import org.json.JSONArray;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.spring.angular.microservicios.iservicio.IServicioServ;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@CrossOrigin(origins = {"http://angular:4200","http://localhost:4200"})
@RestController
@RequestMapping(path = "/api/servicio")
public class ServicioCtrl {

    public static final Logger logger = LoggerFactory.getLogger(ServicioCtrl.class);

    @Autowired
    private IServicioServ servicioServ;
    
    @GetMapping(path = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> darServicioPorHotel(@PathVariable String id){

        logger.info("Servicio - Dar servicio por hotel: "+id);

        try {

            JSONArray listaServicios = servicioServ.darServicioPorHotel(id);

            if(listaServicios.isEmpty())
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);

            return ResponseEntity.ok(listaServicios.toString());  
            
        } catch (Exception e) {
            
            logger.error("Servicio - Dar servicio por hotel: ", e);

            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);

        }

            

    }

}
