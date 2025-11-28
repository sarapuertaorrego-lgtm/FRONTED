package diasfestivos.api.infrastructure.mapper;

import diasfestivos.api.domain.model.Pais;
import diasfestivos.api.infrastructure.persistence.entity.PaisEntity;
import org.springframework.stereotype.Component;

@Component
public class PaisMapper {

    /**
     * Convierte de Entity (JPA) a Domain
     */
    public Pais toDomain(PaisEntity entity) {
        if (entity == null) {
            return null;
        }
        
        Pais pais = new Pais();
        pais.setId(entity.getId());
        pais.setNombre(entity.getNombre());
        return pais;
    }

    /**
     * Convierte de Domain a Entity (JPA)
     */
    public PaisEntity toEntity(Pais domain) {
        if (domain == null) {
            return null;
        }
        
        PaisEntity entity = new PaisEntity();
        entity.setId(domain.getId());
        entity.setNombre(domain.getNombre());
        return entity;
    }
}