package diasfestivos.api.infrastructure.persistence.adapter;

import diasfestivos.api.domain.model.Festivo;
import diasfestivos.api.domain.repository.FestivoRepository;
import diasfestivos.api.infrastructure.mapper.FestivoMapper;
import diasfestivos.api.infrastructure.persistence.jpa.FestivoJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class FestivoRepositoryAdapter implements FestivoRepository {

    private final FestivoJpaRepository jpaRepository;
    private final FestivoMapper mapper;

    public FestivoRepositoryAdapter(FestivoJpaRepository jpaRepository, 
                                    FestivoMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public List<Festivo> findAll() {
        return jpaRepository.findAll()
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Festivo> findById(Integer id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public Festivo save(Festivo festivo) {
        var entity = mapper.toEntity(festivo);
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

    @Override
    public List<Festivo> findByPaisId(Integer paisId) {
        return jpaRepository.findByPaisId(paisId)
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public boolean existsByPaisIdAndDiaAndMes(Integer paisId, Integer dia, Integer mes) {
        return jpaRepository.existsByPaisIdAndDiaAndMes(paisId, dia, mes);
    }
}
