package co.spring.angular.microservicios.persistencia.bo;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;

@Entity
public class Hotel {

    @Id
    private long id;

    @OneToOne
    @JoinColumn(name = "id_direccion", referencedColumnName = "id")
    private Direccion direccion;

    private String nombre;

    private String descripcion;

    @ManyToMany
    @JoinTable(
        name = "hotel_tiene_servicio", joinColumns = @JoinColumn(name = "id_hotel", referencedColumnName = "id"),
        inverseJoinColumns = @JoinColumn(name = "id_servicio", referencedColumnName = "id")
    )
    private List<Servicio> servicios;

    @ManyToMany
    @JoinTable(
        name = "hotel_tiene_critica", joinColumns = @JoinColumn(name = "id_hotel", referencedColumnName = "id"),
        inverseJoinColumns = @JoinColumn(name = "id_critica", referencedColumnName = "id")
    )
    private List<Critica> criticas;

    public Hotel() {
    }

    public Hotel(long id, Direccion direccion, String nombre, String descripcion) {
        this.id = id;
        this.direccion = direccion;
        this.nombre = nombre;
        this.descripcion = descripcion;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public List<Servicio> getServicios() {
        return servicios;
    }

    public void setServicios(List<Servicio> servicios) {
        this.servicios = servicios;
    }

    public List<Critica> getCriticas() {
        return criticas;
    }

    public void setCriticas(List<Critica> criticas) {
        this.criticas = criticas;
    }

    @Override
    public String toString() {
        return "Hotel [id=" + id + ", direccion=" + direccion + ", nombre=" + nombre + ", descripcion=" + descripcion
                + ", servicios=" + servicios + ", criticas=" + criticas + "]";
    }
    
}
