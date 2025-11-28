package diasfestivos.api.presentation.controller;

import diasfestivos.api.application.service.TipoFestivoService;
import diasfestivos.api.domain.model.TipoFestivo;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tipos")
public class TipoFestivoController {

    private final TipoFestivoService tipoFestivoService;

    public TipoFestivoController(TipoFestivoService tipoFestivoService) {
        this.tipoFestivoService = tipoFestivoService;
    }

    @GetMapping
    public ResponseEntity<List<TipoFestivo>> obtenerTodos() {
        return ResponseEntity.ok(tipoFestivoService.obtenerTodos());
    }

    @GetMapping("/{id}")
    public ResponseEntity<TipoFestivo> obtenerPorId(@PathVariable Integer id) {
        return tipoFestivoService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<TipoFestivo> crear(@RequestBody TipoFestivo tipo) {
        return ResponseEntity.ok(tipoFestivoService.crear(tipo));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TipoFestivo> actualizar(@PathVariable Integer id, @RequestBody TipoFestivo tipo) {
        return tipoFestivoService.actualizar(id, tipo)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        if (tipoFestivoService.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}