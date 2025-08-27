package co.spring.angular.microservicios.controlador;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.spring.angular.microservicios.iservicio.ICriticaServ;

import java.util.List;

import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@CrossOrigin(origins = {"http://angular:4200","http://localhost:4200"})
@RestController
@RequestMapping(path = "/api/critica")
public class CriticaCtrl {

    public static final Logger logger = LoggerFactory.getLogger(CriticaCtrl.class);

    @Autowired
    private ICriticaServ criticaServ;

    @GetMapping(path = "/{id}",produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<?> darCriticaPorHotel (@PathVariable String id) {

        logger.info("Critica - Dar critica por hotel: "+id);

        try {

            List<JSONObject> listaDeCriticas = criticaServ.darCriticaPorHotel(id);

            if(listaDeCriticas.isEmpty())
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            return ResponseEntity.ok(listaDeCriticas.toString());
            
        } catch (Exception e) {
            
            logger.error("Critica - Dar critica por hotel: ", e);

            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }

        

    }
    
}
