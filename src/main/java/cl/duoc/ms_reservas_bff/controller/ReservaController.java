package cl.duoc.ms_reservas_bff.controller;

import cl.duoc.ms_reservas_bff.model.dto.ReservaDTO;
import cl.duoc.ms_reservas_bff.service.ReservaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/reservas")
@Tag(name = "Reservas", description = "Operaciones del BFF para gestionar reservas")
@Slf4j
public class ReservaController {

    private final ReservaService service;

    public ReservaController(ReservaService service) {
        this.service = service;
    }

    @GetMapping
    @Operation(summary = "Listar reservas", description = "Obtiene todas las reservas registradas.")
    @ApiResponse(
            responseCode = "200",
            description = "Reservas obtenidas correctamente",
            content = @Content(array = @ArraySchema(schema = @Schema(implementation = ReservaDTO.class)))
    )
    public ResponseEntity<List<ReservaDTO>> listar() {
        log.info("BFF - GET /api/v1/reservas");
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener reserva por ID", description = "Obtiene una reserva especifica usando su ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Reserva obtenida correctamente",
                    content = @Content(schema = @Schema(implementation = ReservaDTO.class))),
            @ApiResponse(responseCode = "500", description = "Error al obtener la reserva", content = @Content)
    })
    public ResponseEntity<ReservaDTO> obtenerPorId(
            @Parameter(description = "ID de la reserva", example = "1")
            @PathVariable Long id) {
        log.info("BFF - GET /api/v1/reservas/{}", id);
        return ResponseEntity.ok(service.obtenerPorId(id));
    }

    @PostMapping
    @Operation(summary = "Crear reserva", description = "Crea una nueva reserva. El ID enviado en el cuerpo se ignora.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Reserva creada correctamente",
                    content = @Content(schema = @Schema(implementation = ReservaDTO.class))),
            @ApiResponse(responseCode = "400", description = "Datos de reserva invalidos", content = @Content),
            @ApiResponse(responseCode = "500", description = "Error al crear la reserva", content = @Content)
    })
    public ResponseEntity<ReservaDTO> crear(
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos de la reserva a crear",
                    required = true,
                    content = @Content(schema = @Schema(implementation = ReservaDTO.class)))
            @Valid @RequestBody ReservaDTO dto) {
        log.info("BFF - POST /api/v1/reservas, datos: {}", dto);
        dto.setId(null);
        ReservaDTO creado = service.crear(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Actualizar reserva", description = "Actualiza una reserva existente usando el ID del path.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "200", description = "Reserva actualizada correctamente",
                    content = @Content(schema = @Schema(implementation = ReservaDTO.class))),
            @ApiResponse(responseCode = "400", description = "Datos de reserva invalidos", content = @Content),
            @ApiResponse(responseCode = "500", description = "Error al actualizar la reserva", content = @Content)
    })
    public ResponseEntity<ReservaDTO> actualizar(
            @Parameter(description = "ID de la reserva", example = "1")
            @PathVariable Long id,
            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Datos de la reserva a actualizar",
                    required = true,
                    content = @Content(schema = @Schema(implementation = ReservaDTO.class)))
            @Valid @RequestBody ReservaDTO dto) {
        log.info("BFF - PUT /api/v1/reservas/{}", id);
        dto.setId(id);
        return ResponseEntity.ok(service.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Eliminar reserva", description = "Elimina una reserva usando su ID.")
    @ApiResponses(value = {
            @ApiResponse(responseCode = "204", description = "Reserva eliminada correctamente", content = @Content),
            @ApiResponse(responseCode = "500", description = "Error al eliminar la reserva", content = @Content)
    })
    public ResponseEntity<Void> eliminar(
            @Parameter(description = "ID de la reserva", example = "1")
            @PathVariable Long id) {
        log.info("BFF - DELETE /api/v1/reservas/{}", id);
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
