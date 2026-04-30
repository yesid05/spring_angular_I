package co.spring.angular.microservicios.persistencia.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.spring.angular.microservicios.persistencia.bo.Critica;

@Repository
public interface CriticaRepo extends JpaRepository<Critica, Long>{

    @Query(value = "CALL darCriticaPorHotel(:idHotel)", nativeQuery = true)
    List<Object[]> darCriticaPorHotel(@Param("idHotel") String idHotel);

}
