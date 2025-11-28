package diasfestivos.api.domain.repository;

import diasfestivos.api.domain.model.Festivo;
import java.util.List;
import java.util.Optional;

public interface FestivoRepository {
    List<Festivo> findAll();
    Optional<Festivo> findById(Integer id);
    Festivo save(Festivo festivo);
    void deleteById(Integer id);
    boolean existsById(Integer id);
    
    // Métodos personalizados que ya usabas
    List<Festivo> findByPaisId(Integer paisId);
    boolean existsByPaisIdAndDiaAndMes(Integer paisId, Integer dia, Integer mes);
}

