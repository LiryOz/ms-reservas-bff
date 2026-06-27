package cl.duoc.ms_reservas_bff.model.dto;

import jakarta.validation.constraints.*;
import lombok.*;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Data
public class ReservaDTO {

    private Long id;

    @NotNull(message = "El ID del cliente es obligatorio")
    private Long clienteId;

    @NotNull(message = "El ID de la habitación es obligatorio")
    private Long habitacionId;

    @NotNull(message = "La fecha de inicio es obligatoria")
    private LocalDate fechaInicio;

    @NotNull(message = "La fecha de fin es obligatoria")
    private LocalDate fechaFin;

    @NotBlank(message = "El estado de la reserva es obligatorio")
    @Pattern(regexp = "ACTIVA|CANCELADA|FINALIZADA", message = "El estado debe ser: ACTIVA, CANCELADA o FINALIZADA")
    private String estado;
}