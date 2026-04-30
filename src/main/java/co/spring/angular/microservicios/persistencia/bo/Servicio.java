package co.spring.angular.microservicios.persistencia.bo;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Servicio {

    @Id
    private long id;

    private String nombre;

    @ManyToMany(mappedBy = "servicios")
    private List<Hotel> hoteles;

    public Servicio() {
    }

    public Servicio(long id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Servicio [id=" + id + ", nombre=" + nombre + "]";
    }
        
}
