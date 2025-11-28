package diasfestivos.api.presentation.controller;

import diasfestivos.api.application.dto.FestivoDelAnioResponse;
import diasfestivos.api.application.dto.FestivoRequest;
import diasfestivos.api.application.dto.FestivoResponse;
import diasfestivos.api.application.service.FestivoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/festivos")
public class FestivoController {

    private final FestivoService festivoService;

    public FestivoController(FestivoService festivoService) {
        this.festivoService = festivoService;
    }

    @GetMapping
    public ResponseEntity<List<FestivoResponse>> obtenerTodos() {
        return ResponseEntity.ok(festivoService.obtenerTodos());
    }

    @GetMapping("/{id}")
public ResponseEntity<FestivoResponse> obtenerPorId(@PathVariable Integer id) {
    return festivoService.obtenerPorId(id)
            .map(ResponseEntity::ok)
            .orElseGet(() -> ResponseEntity.notFound().build());
}

    @PostMapping
public ResponseEntity<?> crear(@RequestBody FestivoRequest request) {
    return festivoService.crear(request)
            .map(festivo -> ResponseEntity.ok((Object) festivo))
            .orElseGet(() -> ResponseEntity.badRequest()
                    .body(Map.of("error", "País o TipoFestivo no encontrados (ids inválidos).")));
}

    @PutMapping("/{id}")
public ResponseEntity<?> actualizar(@PathVariable Integer id, @RequestBody FestivoRequest request) {
    return festivoService.actualizar(id, request)
            .map(festivo -> ResponseEntity.ok((Object) festivo))
            .orElseGet(() -> ResponseEntity.notFound().build());
}

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
        if (festivoService.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/validar")
    public ResponseEntity<?> validarFestivo(
            @RequestParam Integer paisId,
            @RequestParam String fecha) {
        try {
            LocalDate localDate = LocalDate.parse(fecha);
            boolean esFestivo = festivoService.validarFestivo(paisId, localDate);

            if (esFestivo) {
                return ResponseEntity.ok(Map.of("mensaje", "Es Festivo"));
            } else {
                return ResponseEntity.ok(Map.of("mensaje", "No es Festivo"));
            }

        } catch (DateTimeParseException e) {
            return ResponseEntity.badRequest().body(
                    Map.of("error", "La fecha es inválida o no existe. Usa formato yyyy-MM-dd")
            );
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(
                    Map.of("error", "Error inesperado en el servidor")
            );
        }
    }

    @GetMapping("/por-anio")
    public ResponseEntity<?> listarFestivosPorAnio(
            @RequestParam Integer paisId,
            @RequestParam Integer anio) {
        try {
            List<FestivoDelAnioResponse> festivos = festivoService.obtenerFestivosPorAnio(paisId, anio);
            return ResponseEntity.ok(festivos);
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body(
                    Map.of("error", "Ocurrió un error al calcular los festivos")
            );
        }
    }
}

