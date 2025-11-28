package diasfestivos.api.application.service;

import diasfestivos.api.domain.model.Pais;
import diasfestivos.api.domain.repository.PaisRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PaisService {

    private final PaisRepository paisRepository;

    public PaisService(PaisRepository paisRepository) {
        this.paisRepository = paisRepository;
    }

    public List<Pais> obtenerTodos() {
        return paisRepository.findAll();
    }

    public Optional<Pais> obtenerPorId(Integer id) {
        return paisRepository.findById(id);
    }

    public Pais crear(Pais pais) {
        return paisRepository.save(pais);
    }

    public Optional<Pais> actualizar(Integer id, Pais pais) {
        if (!paisRepository.existsById(id)) {
            return Optional.empty();
        }
        pais.setId(id);
        return Optional.of(paisRepository.save(pais));
    }

    public boolean eliminar(Integer id) {
        if (!paisRepository.existsById(id)) {
            return false;
        }
        paisRepository.deleteById(id);
        return true;
    }
}
