package co.spring.angular.microservicios.persistencia.repositorio;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.spring.angular.microservicios.persistencia.bo.Habitacion;

@Repository
public interface HabitacionRepo extends JpaRepository<Habitacion, Long>{

    @Query(value = "CALL darHabitacionesPorHotel(:fechaInicio,:fechaFin,:unHotel)", nativeQuery = true)
    List<Object[]> darHabitacionesPorHotel(@Param("fechaInicio") String unaFechaInicio, @Param("fechaFin") String unaFechaFin,@Param("unHotel") long unIdHotel);
    
}
