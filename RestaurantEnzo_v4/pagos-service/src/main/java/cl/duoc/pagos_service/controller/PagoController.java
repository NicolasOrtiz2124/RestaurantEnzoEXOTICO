package cl.duoc.pagos_service.controller;

import cl.duoc.pagos_service.dto.PagoConPedidoDTO;
import cl.duoc.pagos_service.dto.PagoDTO;
import cl.duoc.pagos_service.service.PagoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/v1/pagos")
public class PagoController {

    @Autowired
    private PagoService pagoService;

    @GetMapping
    public ResponseEntity<List<PagoDTO>> listar() {
        return ResponseEntity.ok(pagoService.listar());
    }

    // Devuelve el pago con los datos completos del pedido embebidos
    @GetMapping("/{id}")
    public ResponseEntity<PagoConPedidoDTO> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(pagoService.buscarConPedido(id));
    }

    @PostMapping
    public ResponseEntity<PagoDTO> guardar(@Valid @RequestBody PagoDTO dto) {
        return ResponseEntity.ok(pagoService.guardar(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<PagoDTO> actualizar(@PathVariable Long id, @Valid @RequestBody PagoDTO dto) {
        return ResponseEntity.ok(pagoService.actualizar(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        pagoService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
