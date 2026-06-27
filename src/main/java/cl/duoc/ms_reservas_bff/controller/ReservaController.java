package cl.duoc.ms_reservas_bff.controller;

import cl.duoc.ms_reservas_bff.model.dto.ReservaDTO;
import cl.duoc.ms_reservas_bff.service.ReservaService;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/reservas")
@Slf4j
public class ReservaController {

    private final ReservaService service;

    public ReservaController(ReservaService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<ReservaDTO>> listar() {
        log.info("BFF - GET /api/v1/reservas");
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReservaDTO> obtenerPorId(@PathVariable Long id) {
        log.info("BFF - GET /api/v1/reservas/{}", id);
        return ResponseEntity.ok(service.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<ReservaDTO> crear(@Valid @RequestBody ReservaDTO dto) {
        log.info("BFF - POST /api/v1/reservas, datos: {}", dto);
        dto.setId(null);
        ReservaDTO creado = service.crear(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReservaDTO> actualizar(@PathVariable Long id,
                                                 @Valid @RequestBody ReservaDTO dto) {
        log.info("BFF - PUT /api/v1/reservas/{}", id);
        dto.setId(id);
        return ResponseEntity.ok(service.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        log.info("BFF - DELETE /api/v1/reservas/{}", id);
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}