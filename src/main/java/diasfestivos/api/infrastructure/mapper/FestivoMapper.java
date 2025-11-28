package diasfestivos.api.infrastructure.mapper;

import diasfestivos.api.domain.model.Festivo;
import diasfestivos.api.infrastructure.persistence.entity.FestivoEntity;
import org.springframework.stereotype.Component;

@Component
public class FestivoMapper {

    private final PaisMapper paisMapper;
    private final TipoFestivoMapper tipoFestivoMapper;

    public FestivoMapper(PaisMapper paisMapper, TipoFestivoMapper tipoFestivoMapper) {
        this.paisMapper = paisMapper;
        this.tipoFestivoMapper = tipoFestivoMapper;
    }

    /**
     * Convierte de Entity (JPA) a Domain
     */
    public Festivo toDomain(FestivoEntity entity) {
        if (entity == null) {
            return null;
        }
        
        Festivo festivo = new Festivo();
        festivo.setId(entity.getId());
        festivo.setNombre(entity.getNombre());
        festivo.setDia(entity.getDia());
        festivo.setMes(entity.getMes());
        festivo.setDiaspascua(entity.getDiaspascua());
        festivo.setPais(paisMapper.toDomain(entity.getPais()));
        festivo.setTipoFestivo(tipoFestivoMapper.toDomain(entity.getTipoFestivo()));
        return festivo;
    }

    /**
     * Convierte de Domain a Entity (JPA)
     */
    public FestivoEntity toEntity(Festivo domain) {
        if (domain == null) {
            return null;
        }
        
        FestivoEntity entity = new FestivoEntity();
        entity.setId(domain.getId());
        entity.setNombre(domain.getNombre());
        entity.setDia(domain.getDia());
        entity.setMes(domain.getMes());
        entity.setDiaspascua(domain.getDiaspascua());
        entity.setPais(paisMapper.toEntity(domain.getPais()));
        entity.setTipoFestivo(tipoFestivoMapper.toEntity(domain.getTipoFestivo()));
        return entity;
    }
}
