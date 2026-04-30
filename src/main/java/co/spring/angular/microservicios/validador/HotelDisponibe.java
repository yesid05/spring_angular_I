package co.spring.angular.microservicios.validador;

public class HotelDisponibe {

    private String fechaInicio;

    private String fechaFin;

    private String unaCiudad;

    private int unNumeroPasajero;
    
    public HotelDisponibe() {
    }
    
    public HotelDisponibe(String fechaInicio, String fechaFin, String unaCiudad, int unNumeroPasajero) {
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.unaCiudad = unaCiudad;
        this.unNumeroPasajero = unNumeroPasajero;
    }

    public String getFechaInicio() {
        return fechaInicio;
    }

    public void setFechaInicio(String fechaInicio) {
        this.fechaInicio = fechaInicio;
    }

    public String getFechaFin() {
        return fechaFin;
    }

    public void setFechaFin(String fechaFin) {
        this.fechaFin = fechaFin;
    }

    public String getUnaCiudad() {
        return unaCiudad;
    }

    public void setUnaCiudad(String unaCiudad) {
        this.unaCiudad = unaCiudad;
    }

    public int getUnNumeroPasajero() {
        return unNumeroPasajero;
    }

    public void setUnNumeroPasajero(int unNumeroPasajero) {
        this.unNumeroPasajero = unNumeroPasajero;
    }

    @Override
    public String toString() {
        return "HotelDisponibe [fechaInicio=" + fechaInicio + ", fechaFin=" + fechaFin + ", unaCiudad=" + unaCiudad
                + ", unNumeroPasajero=" + unNumeroPasajero + "]";
    }
        
}
