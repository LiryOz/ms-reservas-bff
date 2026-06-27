package cl.duoc.ms_reservas_bff.service;

import cl.duoc.ms_reservas_bff.client.ReservaBsFeignClient;
import cl.duoc.ms_reservas_bff.model.dto.ReservaDTO;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class ReservaService {

    private final ReservaBsFeignClient client;

    public ReservaService(ReservaBsFeignClient client) {
        this.client = client;
    }

    public List<ReservaDTO> listar() {
        log.info("BFF - listando reservas");
        return client.listar();
    }

    public ReservaDTO obtenerPorId(Long id) {
        return client.obtenerPorId(id);
    }

    public ReservaDTO crear(ReservaDTO dto) {
        log.info("BFF - creando reserva");
        return client.crear(dto);
    }

    public ReservaDTO actualizar(Long id, ReservaDTO dto) {
        log.info("BFF - actualizando reserva {}", id);
        return client.actualizar(id, dto);
    }

    public void eliminar(Long id) {
        log.info("BFF - eliminando reserva {}", id);
        client.eliminar(id);
    }
}