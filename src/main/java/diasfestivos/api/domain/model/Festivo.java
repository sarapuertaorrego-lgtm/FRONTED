package diasfestivos.api.domain.model;

public class Festivo {
    private Integer id;
    private String nombre;
    private Integer dia;
    private Integer mes;
    private Integer diaspascua;
    private Pais pais;
    private TipoFestivo tipoFestivo;

    public Festivo() {}

    public Festivo(Integer id, String nombre, Integer dia, Integer mes, 
                   Integer diaspascua, Pais pais, TipoFestivo tipoFestivo) {
        this.id = id;
        this.nombre = nombre;
        this.dia = dia;
        this.mes = mes;
        this.diaspascua = diaspascua;
        this.pais = pais;
        this.tipoFestivo = tipoFestivo;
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

    public Pais getPais() {
        return pais;
    }

    public void setPais(Pais pais) {
        this.pais = pais;
    }

    public TipoFestivo getTipoFestivo() {
        return tipoFestivo;
    }

    public void setTipoFestivo(TipoFestivo tipoFestivo) {
        this.tipoFestivo = tipoFestivo;
    }
}