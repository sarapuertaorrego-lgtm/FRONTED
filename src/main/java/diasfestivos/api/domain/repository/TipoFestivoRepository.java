package diasfestivos.api.domain.repository;

import diasfestivos.api.domain.model.TipoFestivo;
import java.util.List;
import java.util.Optional;

public interface TipoFestivoRepository {
    List<TipoFestivo> findAll();
    Optional<TipoFestivo> findById(Integer id);
    TipoFestivo save(TipoFestivo tipoFestivo);
    void deleteById(Integer id);
    boolean existsById(Integer id);
}