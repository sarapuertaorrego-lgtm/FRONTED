package diasfestivos.api.domain.repository;

import diasfestivos.api.domain.model.Pais;
import java.util.List;
import java.util.Optional;

public interface PaisRepository {
    List<Pais> findAll();
    Optional<Pais> findById(Integer id);
    Pais save(Pais pais);
    void deleteById(Integer id);
    boolean existsById(Integer id);
}
