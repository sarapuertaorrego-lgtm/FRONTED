package diasfestivos.api.infrastructure.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "pais")
public class PaisEntity {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String nombre;

    // Constructor vacío (requerido por JPA)
    public PaisEntity() {}

    public PaisEntity(Integer id, String nombre) {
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
