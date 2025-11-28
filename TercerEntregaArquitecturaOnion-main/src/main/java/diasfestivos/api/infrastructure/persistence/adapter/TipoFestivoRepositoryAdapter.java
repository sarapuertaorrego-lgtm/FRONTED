package diasfestivos.api.infrastructure.persistence.adapter;

import diasfestivos.api.domain.model.TipoFestivo;
import diasfestivos.api.domain.repository.TipoFestivoRepository;
import diasfestivos.api.infrastructure.mapper.TipoFestivoMapper;
import diasfestivos.api.infrastructure.persistence.jpa.TipoFestivoJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class TipoFestivoRepositoryAdapter implements TipoFestivoRepository {

    private final TipoFestivoJpaRepository jpaRepository;
    private final TipoFestivoMapper mapper;

    public TipoFestivoRepositoryAdapter(TipoFestivoJpaRepository jpaRepository, 
                                        TipoFestivoMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public List<TipoFestivo> findAll() {
        return jpaRepository.findAll()
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<TipoFestivo> findById(Integer id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public TipoFestivo save(TipoFestivo tipoFestivo) {
        var entity = mapper.toEntity(tipoFestivo);
        var savedEntity = jpaRepository.save(entity);
        return mapper.toDomain(savedEntity);
    }

    @Override
    public void deleteById(Integer id) {
        jpaRepository.deleteById(id);
    }

    @Override
    public boolean existsById(Integer id) {
        return jpaRepository.existsById(id);
    }
}