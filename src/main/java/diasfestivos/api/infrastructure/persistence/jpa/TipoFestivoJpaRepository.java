package diasfestivos.api.infrastructure.persistence.jpa;

import diasfestivos.api.infrastructure.persistence.entity.TipoFestivoEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TipoFestivoJpaRepository extends JpaRepository<TipoFestivoEntity, Integer> {
    // Spring Data JPA genera automáticamente las implementaciones
}