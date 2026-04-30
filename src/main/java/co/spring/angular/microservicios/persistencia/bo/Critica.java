package co.spring.angular.microservicios.persistencia.bo;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;

@Entity
public class Critica {

    @Id
    private long id;

    private double calificacion;

    private String descripcion;

    @ManyToMany(mappedBy = "criticas")
    private List<Hotel> hoteles;
    
    public Critica() {
    }
    
    public Critica(long id, double calificacion, String descripcion) {
        this.id = id;
        this.calificacion = calificacion;
        this.descripcion = descripcion;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public double getCalificacion() {
        return calificacion;
    }

    public void setCalificacion(double calificacion) {
        this.calificacion = calificacion;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    @Override
    public String toString() {
        return "Critica [id=" + id + ", calificacion=" + calificacion + ", descripcion=" + descripcion + "]";
    }

}
