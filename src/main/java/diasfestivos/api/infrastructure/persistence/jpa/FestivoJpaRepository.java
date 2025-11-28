package diasfestivos.api.infrastructure.persistence.jpa;

import diasfestivos.api.infrastructure.persistence.entity.FestivoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FestivoJpaRepository extends JpaRepository<FestivoEntity, Integer> {
    
    // Métodos de consulta personalizados
    List<FestivoEntity> findByPaisId(Integer paisId);
    
    boolean existsByPaisIdAndDiaAndMes(Integer paisId, Integer dia, Integer mes);
}
