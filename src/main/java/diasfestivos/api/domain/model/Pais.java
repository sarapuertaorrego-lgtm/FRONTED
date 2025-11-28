package diasfestivos.api.domain.model;

public class Pais {
    private Integer id;
    private String nombre;

    // Constructor vacío
    public Pais() {}

    // Constructor con parámetros
    public Pais(Integer id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    // Getters y Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}