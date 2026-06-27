package cl.duoc.ms_reservas_bff.client;

import cl.duoc.ms_reservas_bff.model.dto.ReservaDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "ms-reservas-bs", url = "${ms-reservas-bs.url}")
public interface ReservaBsFeignClient {

    @GetMapping("/api/v1/reservas")
    List<ReservaDTO> listar();

    @PostMapping("/api/v1/reservas")
    ReservaDTO crear(@RequestBody ReservaDTO reservaDTO);

    @GetMapping("/api/v1/reservas/{id}")
    ReservaDTO obtenerPorId(@PathVariable("id") Long id);

    @PutMapping("/api/v1/reservas/{id}")
    ReservaDTO actualizar(@PathVariable("id") Long id, @RequestBody ReservaDTO reservaDTO);

    @DeleteMapping("/api/v1/reservas/{id}")
    void eliminar(@PathVariable("id") Long id);
}