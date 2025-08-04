package co.spring.angular.microservicios.servicio;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import co.spring.angular.microservicios.iservicio.IImagenServ;
import co.spring.angular.microservicios.persistencia.bo.Hotel;
import co.spring.angular.microservicios.persistencia.bo.Imagen;
import co.spring.angular.microservicios.persistencia.repositorio.ImagenRepo;

@Service
public class ImagenServ implements IImagenServ{

    @Value("${server.url.img}")
    private String serverUrlImg;

    @Autowired
    private ImagenRepo imagenRepo;

    @Override
    public List<Imagen> buscarPorHotel(long id) {

        Hotel unHotel = new Hotel();
        unHotel.setId(id);

        List<Imagen> listaDeImagenes = imagenRepo.findByHotel(unHotel);

        return listaDeImagenes.stream().map((unaImagen) -> {
            return new Imagen(unaImagen.getId(), null, serverUrlImg+Imagen.URL_IMG+unaImagen.getRuta(), unaImagen.isPrincipal());
        }).collect(Collectors.toList());

    }

}
