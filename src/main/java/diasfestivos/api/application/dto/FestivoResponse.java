package diasfestivos.api.application.dto;

public class FestivoResponse {
    private Integer id;
    private String nombre;
    private Integer dia;
    private Integer mes;
    private Integer diaspascua;
    private String nombrePais;
    private String tipoFestivo;

    public FestivoResponse() {}

    public FestivoResponse(Integer id, String nombre, Integer dia, Integer mes, 
                          Integer diaspascua, String nombrePais, String tipoFestivo) {
        this.id = id;
        this.nombre = nombre;
        this.dia = dia;
        this.mes = mes;
        this.diaspascua = diaspascua;
        this.nombrePais = nombrePais;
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

    public String getNombrePais() {
        return nombrePais;
    }

    public void setNombrePais(String nombrePais) {
        this.nombrePais = nombrePais;
    }

    public String getTipoFestivo() {
        return tipoFestivo;
    }

    public void setTipoFestivo(String tipoFestivo) {
        this.tipoFestivo = tipoFestivo;
    }
}