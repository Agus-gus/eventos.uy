package logica;

import java.time.LocalDate;

public class Registro {

    private LocalDate fechaAlta;
    private float costo;
    private Asistente asist;
    private Edicion edicion;

    public Edicion getEdicion() {
        return this. edicion;
    }

    public void setEdicion(Edicion edicion) {
        this. edicion =  edicion;
    }

    public Asistente getAsist() {
        return this. asist;
    }

    public void setAsist(Asistente asist) {
        this. asist =  asist;
    }

    public float getCosto() {
        return this. costo;
    }

    public void setCosto(float costo) {
        this. costo =  costo;
    }

    public LocalDate getFechaAlta() {
        return this. fechaAlta;
    }

    public void setFechaAlta(LocalDate fechaAlta) {
        this. fechaAlta =  fechaAlta;
    }
}
