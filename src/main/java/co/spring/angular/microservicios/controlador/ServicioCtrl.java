package co.spring.angular.microservicios.controlador;

import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import co.spring.angular.microservicios.iservicio.IServicioServ;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping(path = "/api/servicio")
public class ServicioCtrl {

    public static final Logger logger = LoggerFactory.getLogger(ServicioCtrl.class);

    @Autowired
    private IServicioServ servicioServ;
    
    @GetMapping("/{id}")
    public ResponseEntity<?> darServicioPorHotel(@PathVariable String id){

        List<Map<Object,Object>> listaServicios = servicioServ.darServicioPorHotel(id);

        if(listaServicios.isEmpty())
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);

        return ResponseEntity.ok(listaServicios);      

    }

}
