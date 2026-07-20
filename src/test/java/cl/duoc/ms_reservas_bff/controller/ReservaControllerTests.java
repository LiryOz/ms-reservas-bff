package cl.duoc.ms_reservas_bff.controller;

import cl.duoc.ms_reservas_bff.model.dto.ReservaDTO;
import cl.duoc.ms_reservas_bff.service.ReservaService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDate;
import java.util.List;

import static org.hamcrest.Matchers.hasItem;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ReservaController.class)
class ReservaControllerTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockBean
    private ReservaService reservaService;

    @Test
    void listarRetornaReservas() throws Exception {
        when(reservaService.listar()).thenReturn(List.of(reserva()));

        mockMvc.perform(get("/api/v1/reservas"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].id").value(1L))
                .andExpect(jsonPath("$[0].clienteId").value(10L))
                .andExpect(jsonPath("$[0].habitacionId").value(20L))
                .andExpect(jsonPath("$[0].estado").value("ACTIVA"));

        verify(reservaService).listar();
    }

    @Test
    void obtenerPorIdRetornaReserva() throws Exception {
        when(reservaService.obtenerPorId(1L)).thenReturn(reserva());

        mockMvc.perform(get("/api/v1/reservas/{id}", 1L))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(1L))
                .andExpect(jsonPath("$.estado").value("ACTIVA"));

        verify(reservaService).obtenerPorId(1L);
    }

    @Test
    void crearLimpiaIdYRetornaCreated() throws Exception {
        ReservaDTO request = reserva();
        ReservaDTO response = reserva();
        response.setId(99L);
        when(reservaService.crear(any(ReservaDTO.class))).thenReturn(response);

        mockMvc.perform(post("/api/v1/reservas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(99L));

        verify(reservaService).crear(argThatReservaConId(null));
    }

    @Test
    void actualizarUsaIdDelPathYRetornaReserva() throws Exception {
        ReservaDTO request = reserva();
        request.setId(5L);
        ReservaDTO response = reserva();
        response.setId(7L);
        when(reservaService.actualizar(eq(7L), any(ReservaDTO.class))).thenReturn(response);

        mockMvc.perform(put("/api/v1/reservas/{id}", 7L)
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(request)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(7L));

        verify(reservaService).actualizar(eq(7L), argThatReservaConId(7L));
    }

    @Test
    void eliminarRetornaNoContent() throws Exception {
        mockMvc.perform(delete("/api/v1/reservas/{id}", 1L))
                .andExpect(status().isNoContent());

        verify(reservaService).eliminar(1L);
    }

    @Test
    void crearConDatosInvalidosRetornaBadRequest() throws Exception {
        ReservaDTO invalida = reserva();
        invalida.setClienteId(null);
        invalida.setEstado("PENDIENTE");

        mockMvc.perform(post("/api/v1/reservas")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalida)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").value(400))
                .andExpect(jsonPath("$.errors", hasItem("clienteId: El ID del cliente es obligatorio")))
                .andExpect(jsonPath("$.errors", hasItem("estado: El estado debe ser: ACTIVA, CANCELADA o FINALIZADA")));

        verifyNoInteractions(reservaService);
    }

    private static ReservaDTO argThatReservaConId(Long id) {
        return org.mockito.ArgumentMatchers.argThat(reserva -> reserva != null && java.util.Objects.equals(reserva.getId(), id));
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
