package diasfestivos.api.application.dto;

public class FestivoDelAnioResponse {
    private String nombre;
    private String fecha;
    private String diaSemana;

    public FestivoDelAnioResponse() {}

    public FestivoDelAnioResponse(String nombre, String fecha, String diaSemana) {
        this.nombre = nombre;
        this.fecha = fecha;
        this.diaSemana = diaSemana;
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getDiaSemana() {
        return diaSemana;
    }

    public void setDiaSemana(String diaSemana) {
        this.diaSemana = diaSemana;
    }
}
