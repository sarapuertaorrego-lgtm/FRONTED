package diasfestivos.api.application.service;

import diasfestivos.api.application.dto.FestivoDelAnioResponse;
import diasfestivos.api.application.dto.FestivoRequest;
import diasfestivos.api.application.dto.FestivoResponse;
import diasfestivos.api.domain.model.Festivo;
import diasfestivos.api.domain.model.Pais;
import diasfestivos.api.domain.model.TipoFestivo;
import diasfestivos.api.domain.repository.FestivoRepository;
import diasfestivos.api.domain.repository.PaisRepository;
import diasfestivos.api.domain.repository.TipoFestivoRepository;
import diasfestivos.api.domain.service.CalculoPascuaService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class FestivoService {

    private final FestivoRepository festivoRepository;
    private final PaisRepository paisRepository;
    private final TipoFestivoRepository tipoFestivoRepository;
    private final CalculoPascuaService calculoPascuaService;

    public FestivoService(FestivoRepository festivoRepository,
                         PaisRepository paisRepository,
                         TipoFestivoRepository tipoFestivoRepository) {
        this.festivoRepository = festivoRepository;
        this.paisRepository = paisRepository;
        this.tipoFestivoRepository = tipoFestivoRepository;
        this.calculoPascuaService = new CalculoPascuaService();
    }

    public List<FestivoResponse> obtenerTodos() {
        List<Festivo> festivos = festivoRepository.findAll();
        return festivos.stream()
                .map(this::convertirAResponse)
                .toList();
    }

    public Optional<FestivoResponse> obtenerPorId(Integer id) {
        return festivoRepository.findById(id)
                .map(this::convertirAResponse);
    }

    public Optional<FestivoResponse> crear(FestivoRequest request) {
        Optional<Pais> pais = paisRepository.findById(request.getPaisId());
        Optional<TipoFestivo> tipo = tipoFestivoRepository.findById(request.getTipoId());

        if (pais.isEmpty() || tipo.isEmpty()) {
            return Optional.empty();
        }

        Festivo festivo = new Festivo();
        festivo.setNombre(request.getNombre());
        festivo.setDia(request.getDia());
        festivo.setMes(request.getMes());
        festivo.setDiaspascua(request.getDiaspascua());
        festivo.setPais(pais.get());
        festivo.setTipoFestivo(tipo.get());

        Festivo guardado = festivoRepository.save(festivo);
        return Optional.of(convertirAResponse(guardado));
    }

    public Optional<FestivoResponse> actualizar(Integer id, FestivoRequest request) {
        Optional<Festivo> festivoExistente = festivoRepository.findById(id);
        if (festivoExistente.isEmpty()) {
            return Optional.empty();
        }

        Optional<Pais> pais = paisRepository.findById(request.getPaisId());
        Optional<TipoFestivo> tipo = tipoFestivoRepository.findById(request.getTipoId());

        if (pais.isEmpty() || tipo.isEmpty()) {
            return Optional.empty();
        }

        Festivo festivo = festivoExistente.get();
        festivo.setNombre(request.getNombre());
        festivo.setDia(request.getDia());
        festivo.setMes(request.getMes());
        festivo.setDiaspascua(request.getDiaspascua());
        festivo.setPais(pais.get());
        festivo.setTipoFestivo(tipo.get());

        Festivo actualizado = festivoRepository.save(festivo);
        return Optional.of(convertirAResponse(actualizado));
    }

    public boolean eliminar(Integer id) {
        if (!festivoRepository.existsById(id)) {
            return false;
        }
        festivoRepository.deleteById(id);
        return true;
    }

    public boolean validarFestivo(Integer paisId, LocalDate fecha) {
        int dia = fecha.getDayOfMonth();
        int mes = fecha.getMonthValue();
        return festivoRepository.existsByPaisIdAndDiaAndMes(paisId, dia, mes);
    }

    public List<FestivoDelAnioResponse> obtenerFestivosPorAnio(Integer paisId, Integer anio) {
        List<Festivo> festivos = festivoRepository.findByPaisId(paisId);
        List<FestivoDelAnioResponse> resultado = new ArrayList<>();

        for (Festivo festivo : festivos) {
            LocalDate fechaFestivo = calculoPascuaService.calcularFechaFestivo(
                    festivo.getTipoFestivo().getId(),
                    anio,
                    festivo.getMes(),
                    festivo.getDia(),
                    festivo.getDiaspascua()
            );

            if (fechaFestivo != null) {
                resultado.add(new FestivoDelAnioResponse(
                        festivo.getNombre(),
                        fechaFestivo.toString(),
                        fechaFestivo.getDayOfWeek().toString()
                ));
            }
        }

        return resultado;
    }

    // Método auxiliar para convertir Domain a DTO
    private FestivoResponse convertirAResponse(Festivo festivo) {
        return new FestivoResponse(
                festivo.getId(),
                festivo.getNombre(),
                festivo.getDia(),
                festivo.getMes(),
                festivo.getDiaspascua(),
                festivo.getPais().getNombre(),
                festivo.getTipoFestivo().getTipo()
        );
    }
}
