package co.spring.angular.microservicios.persistencia.bo;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Ciudad {

    @Id
    private long id;

    @ManyToOne()
    @JoinColumn(name = "id_pais", referencedColumnName = "id")
    private Pais pais;

    private String nombre;

    public Ciudad() {
    }

    public Ciudad(long id, Pais pais, String nombre) {
        this.id = id;
        this.pais = pais;
        this.nombre = nombre;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public Pais getPais() {
        return pais;
    }
    public void setPais(Pais pais) {
        this.pais = pais;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "Ciudad [id=" + id + ", pais=" + pais + ", nombre=" + nombre + "]";
    }
    
}
