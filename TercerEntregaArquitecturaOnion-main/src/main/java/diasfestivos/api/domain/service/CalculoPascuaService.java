package diasfestivos.api.domain.service;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.temporal.TemporalAdjusters;

public class CalculoPascuaService {

    /**
     * Calcula el Domingo de Pascua para un año específico
     * usando el algoritmo de Butcher-Meeus
     */
    public LocalDate calcularDomingoPascua(int anio) {
        int a = anio % 19;
        int b = anio % 4;
        int c = anio % 7;
        int d = (19 * a + 24) % 30;
        int dias = d + (2 * b + 4 * c + 6 * d + 5) % 7;
        
        LocalDate domingoRamos = LocalDate.of(anio, 3, 15).plusDays(dias);
        return domingoRamos.plusDays(7); // Pascua = Domingo Ramos + 7
    }

    /**
     * Mueve una fecha al siguiente lunes si no cae en lunes
     * (para festivos tipo "puente")
     */
    public LocalDate moverALunes(LocalDate fecha) {
        if (fecha.getDayOfWeek() != DayOfWeek.MONDAY) {
            return fecha.with(TemporalAdjusters.next(DayOfWeek.MONDAY));
        }
        return fecha;
    }

    /**
     * Calcula la fecha de un festivo según su tipo
     * Tipo 1: Fecha fija
     * Tipo 2: Fecha fija movida a lunes (puente)
     * Tipo 3: Relativa a Pascua
     * Tipo 4: Relativa a Pascua movida a lunes
     */
    public LocalDate calcularFechaFestivo(int tipoId, int anio, Integer mes, Integer dia, Integer diasPascua) {
        LocalDate pascua = calcularDomingoPascua(anio);
        
        return switch (tipoId) {
            case 1 -> LocalDate.of(anio, mes, dia); // Fijo
            case 2 -> moverALunes(LocalDate.of(anio, mes, dia)); // Puente
            case 3 -> pascua.plusDays(diasPascua); // Pascua
            case 4 -> moverALunes(pascua.plusDays(diasPascua)); // Pascua + Puente
            default -> null;
        };
    }
}
