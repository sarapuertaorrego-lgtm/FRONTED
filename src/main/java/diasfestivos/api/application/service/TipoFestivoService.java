package diasfestivos.api.application.service;

import diasfestivos.api.domain.model.TipoFestivo;
import diasfestivos.api.domain.repository.TipoFestivoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TipoFestivoService {

    private final TipoFestivoRepository tipoFestivoRepository;

    public TipoFestivoService(TipoFestivoRepository tipoFestivoRepository) {
        this.tipoFestivoRepository = tipoFestivoRepository;
    }

    public List<TipoFestivo> obtenerTodos() {
        return tipoFestivoRepository.findAll();
    }

    public Optional<TipoFestivo> obtenerPorId(Integer id) {
        return tipoFestivoRepository.findById(id);
    }

    public TipoFestivo crear(TipoFestivo tipoFestivo) {
        return tipoFestivoRepository.save(tipoFestivo);
    }

    public Optional<TipoFestivo> actualizar(Integer id, TipoFestivo tipoFestivo) {
        if (!tipoFestivoRepository.existsById(id)) {
            return Optional.empty();
        }
        tipoFestivo.setId(id);
        return Optional.of(tipoFestivoRepository.save(tipoFestivo));
    }

    public boolean eliminar(Integer id) {
        if (!tipoFestivoRepository.existsById(id)) {
            return false;
        }
        tipoFestivoRepository.deleteById(id);
        return true;
    }
}