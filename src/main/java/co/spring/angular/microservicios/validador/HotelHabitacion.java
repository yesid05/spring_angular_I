package co.spring.angular.microservicios.validador;

public class HotelHabitacion {

    private String fechaInicio;

    private String fechaFin;

    private long id;

    public HotelHabitacion(){}

    public HotelHabitacion(String fechaInicio, String fechaFin, long id) {
        this.fechaInicio = fechaInicio;
        this.fechaFin = fechaFin;
        this.id = id;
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

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "HotelHabitacion [fechaInicio=" + fechaInicio + ", fechaFin=" + fechaFin + ", id=" + id + "]";
    }    

}
