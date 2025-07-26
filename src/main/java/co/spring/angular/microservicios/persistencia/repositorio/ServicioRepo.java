package co.spring.angular.microservicios.persistencia.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.spring.angular.microservicios.persistencia.bo.Servicio;

@Repository
public interface ServicioRepo extends JpaRepository<Servicio, Long>{

    @Query(value = "CALL darServicioPorHotel(:idHotel)", nativeQuery = true)
    List<Object[]> darServicioPorHotel(@Param("idHotel") String unIdHotel);

}
