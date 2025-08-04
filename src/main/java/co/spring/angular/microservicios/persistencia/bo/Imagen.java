package co.spring.angular.microservicios.persistencia.bo;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Imagen {

    public static final String URL_IMG = "/img/";

    @Id
    private long id;

    @ManyToOne
    @JoinColumn(name = "id_hotel", referencedColumnName = "id")
    private Hotel hotel;

    private String ruta;

    private boolean principal;

    public Imagen() {
    }
    
    public Imagen(long id, Hotel hotel, String ruta, boolean principal) {
        this.id = id;
        this.hotel = hotel;
        this.ruta = ruta;
        this.principal = principal;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Hotel getHotel() {
        return hotel;
    }

    public void setHotel(Hotel hotel) {
        this.hotel = hotel;
    }

    public String getRuta() {
        return ruta;
    }

    public void setRuta(String ruta) {
        this.ruta = ruta;
    }

    public boolean isPrincipal() {
        return principal;
    }

    public void setPrincipal(boolean principal) {
        this.principal = principal;
    }

    @Override
    public String toString() {
        return "Imagen [id=" + id + ", hotel=" + hotel + ", ruta=" + ruta + ", principal=" + principal + "]";
    }
    
}
