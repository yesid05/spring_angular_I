package co.spring.angular.microservicios.persistencia.repositorio;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import co.spring.angular.microservicios.persistencia.bo.Hotel;

@Repository
public interface HotelRepo extends JpaRepository<Hotel, Long>{

    @Query(value = "CALL darHotelesDisponibles(:fechaInicio,:fechaFin,:unaCiudad,:numeroPasajero)", nativeQuery = true)
    List<Object[]> darHotelesDisponibles(@Param("fechaInicio") String unaFechaInicio, @Param("fechaFin") String unaFechaFin,@Param("unaCiudad") String unaCiudad, @Param("numeroPasajero") int unNumeroPasajero);

    @Query(value = "CALL darHotelPorNombre(:unNombre)", nativeQuery = true)
    List<Object[]> darHotelPorNombre(@Param("unNombre") String unNombre);


    Optional<Hotel> findById(long id);

}
