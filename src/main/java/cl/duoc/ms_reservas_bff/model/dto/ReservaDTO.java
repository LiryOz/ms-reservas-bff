package cl.duoc.ms_reservas_bff.model.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Data
@Schema(description = "Datos de una reserva del Hotel de Gatos")
public class ReservaDTO {

    @Schema(description = "Identificador unico de la reserva", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    @Schema(description = "Identificador del cliente asociado a la reserva", example = "10", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "El ID del cliente es obligatorio")
    private Long clienteId;

    @NotNull(message = "El ID de la habitación es obligatorio")
    @Schema(description = "Identificador de la habitacion reservada", example = "20", requiredMode = Schema.RequiredMode.REQUIRED)
    private Long habitacionId;

    @Schema(description = "Fecha de inicio de la reserva", example = "2026-07-20", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "La fecha de inicio es obligatoria")
    private LocalDate fechaInicio;

    @Schema(description = "Fecha de fin de la reserva", example = "2026-07-22", requiredMode = Schema.RequiredMode.REQUIRED)
    @NotNull(message = "La fecha de fin es obligatoria")
    private LocalDate fechaFin;

    @Schema(description = "Estado actual de la reserva", example = "ACTIVA", allowableValues = {"ACTIVA", "CANCELADA", "FINALIZADA"}, requiredMode = Schema.RequiredMode.REQUIRED)
    @NotBlank(message = "El estado de la reserva es obligatorio")
    @Pattern(regexp = "ACTIVA|CANCELADA|FINALIZADA", message = "El estado debe ser: ACTIVA, CANCELADA o FINALIZADA")
    private String estado;
}
