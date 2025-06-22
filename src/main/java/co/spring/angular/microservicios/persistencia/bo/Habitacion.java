package co.spring.angular.microservicios.persistencia.bo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Habitacion {

    @Id
    private long id;

    @ManyToOne
    @JoinColumn(name = "id_hotel", referencedColumnName = "id")
    private Hotel hotel;

    private String numero;

    private String descripcion;

    @Column(name = "numero_pasajero")
    private int numeroPasajero;

    private double precio;

    public Habitacion() {
    }

    public Habitacion(long id, Hotel hotel, String numero, String descripcion, int numeroPasajero, double precio) {
        this.id = id;
        this.hotel = hotel;
        this.numero = numero;
        this.descripcion = descripcion;
        this.numeroPasajero = numeroPasajero;
        this.precio = precio;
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

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public int getNumeroPasajero() {
        return numeroPasajero;
    }

    public void setNumeroPasajero(int numeroPasajero) {
        this.numeroPasajero = numeroPasajero;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "Habitacion [id=" + id + ", hotel=" + hotel + ", numero=" + numero + ", descripcion=" + descripcion
                + ", numeroPasajero=" + numeroPasajero + ", precio=" + precio + "]";
    }

}
