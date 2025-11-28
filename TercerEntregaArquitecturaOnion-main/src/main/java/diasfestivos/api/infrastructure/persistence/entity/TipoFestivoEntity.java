package diasfestivos.api.infrastructure.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "tipofestivo")
public class TipoFestivoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String tipo;

    public TipoFestivoEntity() {}

    public TipoFestivoEntity(Integer id, String tipo) {
        this.id = id;
        this.tipo = tipo;
    }

    // Getters y Setters
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
}
