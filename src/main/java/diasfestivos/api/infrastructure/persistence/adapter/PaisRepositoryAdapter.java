package diasfestivos.api.infrastructure.persistence.adapter;

import diasfestivos.api.domain.model.Pais;
import diasfestivos.api.domain.repository.PaisRepository;
import diasfestivos.api.infrastructure.mapper.PaisMapper;
import diasfestivos.api.infrastructure.persistence.jpa.PaisJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class PaisRepositoryAdapter implements PaisRepository {

    private final PaisJpaRepository jpaRepository;
    private final PaisMapper mapper;

    public PaisRepositoryAdapter(PaisJpaRepository jpaRepository, PaisMapper mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = mapper;
    }

    @Override
    public List<Pais> findAll() {
        return jpaRepository.findAll()
                .stream()
                .map(mapper::toDomain)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<Pais> findById(Integer id) {
        return jpaRepository.findById(id)
                .map(mapper::toDomain);
    }

    @Override
    public Pais save(Pais pais) {
        var entity = mapper.toEntity(pais);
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
