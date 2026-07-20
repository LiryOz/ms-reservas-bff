package cl.duoc.ms_reservas_bff.service;

import cl.duoc.ms_reservas_bff.client.ReservaBsFeignClient;
import cl.duoc.ms_reservas_bff.model.dto.ReservaDTO;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ReservaServiceTests {

    @Mock
    private ReservaBsFeignClient client;

    @InjectMocks
    private ReservaService reservaService;

    @Test
    void listarRetornaReservasDelClienteFeign() {
        List<ReservaDTO> reservas = List.of(reserva());
        when(client.listar()).thenReturn(reservas);

        List<ReservaDTO> resultado = reservaService.listar();

        assertThat(resultado).isSameAs(reservas);
        verify(client).listar();
    }

    @Test
    void obtenerPorIdRetornaReservaDelClienteFeign() {
        ReservaDTO reserva = reserva();
        when(client.obtenerPorId(1L)).thenReturn(reserva);

        ReservaDTO resultado = reservaService.obtenerPorId(1L);

        assertThat(resultado).isSameAs(reserva);
        verify(client).obtenerPorId(1L);
    }

    @Test
    void crearEnviaReservaAlClienteFeign() {
        ReservaDTO request = reserva();
        ReservaDTO response = reserva();
        response.setId(2L);
        when(client.crear(request)).thenReturn(response);

        ReservaDTO resultado = reservaService.crear(request);

        assertThat(resultado).isSameAs(response);
        verify(client).crear(request);
    }

    @Test
    void actualizarEnviaIdYReservaAlClienteFeign() {
        ReservaDTO request = reserva();
        ReservaDTO response = reserva();
        response.setId(3L);
        when(client.actualizar(3L, request)).thenReturn(response);

        ReservaDTO resultado = reservaService.actualizar(3L, request);

        assertThat(resultado).isSameAs(response);
        verify(client).actualizar(3L, request);
    }

    @Test
    void eliminarEnviaIdAlClienteFeign() {
        reservaService.eliminar(1L);

        verify(client).eliminar(1L);
    }

    private static ReservaDTO reserva() {
        return new ReservaDTO(
                1L,
                10L,
                20L,
                LocalDate.of(2026, 7, 20),
                LocalDate.of(2026, 7, 22),
                "ACTIVA"
        );
    }
}
