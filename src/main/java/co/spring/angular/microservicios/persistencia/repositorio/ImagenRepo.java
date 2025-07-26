package co.spring.angular.microservicios.persistencia.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import co.spring.angular.microservicios.persistencia.bo.Hotel;
import co.spring.angular.microservicios.persistencia.bo.Imagen;

@Repository
public interface ImagenRepo extends JpaRepository<Imagen, Long>{

    List<Imagen> findByHotel(Hotel unHotel);

}
