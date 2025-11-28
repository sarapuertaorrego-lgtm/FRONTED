package diasfestivos.api.infrastructure.persistence.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "festivo")
public class FestivoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String nombre;

    private Integer dia;
    private Integer mes;

    @Column(name = "diaspascua")
    private Integer diaspascua;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "idpais", nullable = false)
    private PaisEntity pais;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "idtipo", nullable = false)
    private TipoFestivoEntity tipoFestivo;

    public FestivoEntity() {}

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

    public Integer getDia() {
        return dia;
    }

    public void setDia(Integer dia) {
        this.dia = dia;
    }

    public Integer getMes() {
        return mes;
    }

    public void setMes(Integer mes) {
        this.mes = mes;
    }

    public Integer getDiaspascua() {
        return diaspascua;
    }

    public void setDiaspascua(Integer diaspascua) {
        this.diaspascua = diaspascua;
    }

    public PaisEntity getPais() {
        return pais;
    }

    public void setPais(PaisEntity pais) {
        this.pais = pais;
    }

    public TipoFestivoEntity getTipoFestivo() {
        return tipoFestivo;
    }

    public void setTipoFestivo(TipoFestivoEntity tipoFestivo) {
        this.tipoFestivo = tipoFestivo;
    }
}
