package co.spring.angular.microservicios.validador;

public class HotelNombre {

    private String nombre;

    public HotelNombre(){}
    
    public HotelNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "HotelNombre [nombre=" + nombre + "]";
    }

}
