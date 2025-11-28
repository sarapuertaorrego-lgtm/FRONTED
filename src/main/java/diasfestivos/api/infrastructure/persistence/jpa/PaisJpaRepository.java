package diasfestivos.api.infrastructure.persistence.jpa;

import diasfestivos.api.infrastructure.persistence.entity.PaisEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PaisJpaRepository extends JpaRepository<PaisEntity, Integer> {
    // Spring Data JPA genera automáticamente las implementaciones
}