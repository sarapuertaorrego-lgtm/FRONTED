package diasfestivos.api.infrastructure.mapper;

import diasfestivos.api.domain.model.TipoFestivo;
import diasfestivos.api.infrastructure.persistence.entity.TipoFestivoEntity;
import org.springframework.stereotype.Component;

@Component
public class TipoFestivoMapper {

    /**
     * Convierte de Entity (JPA) a Domain
     */
    public TipoFestivo toDomain(TipoFestivoEntity entity) {
        if (entity == null) {
            return null;
        }
        
        TipoFestivo tipo = new TipoFestivo();
        tipo.setId(entity.getId());
        tipo.setTipo(entity.getTipo());
        return tipo;
    }

    /**
     * Convierte de Domain a Entity (JPA)
     */
    public TipoFestivoEntity toEntity(TipoFestivo domain) {
        if (domain == null) {
            return null;
        }
        
        TipoFestivoEntity entity = new TipoFestivoEntity();
        entity.setId(domain.getId());
        entity.setTipo(domain.getTipo());
        return entity;
    }
}
