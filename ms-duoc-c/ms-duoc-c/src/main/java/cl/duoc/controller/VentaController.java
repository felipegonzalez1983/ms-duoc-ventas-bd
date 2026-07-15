package cl.duoc.controller;

import cl.duoc.dto.VentaDTO;
import cl.duoc.service.VentaService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Ventas")
public class VentaController {

    private final VentaService ventaService;

    public VentaController(VentaService ventaService) {
        this.ventaService = ventaService;
    }

    @GetMapping
    public ResponseEntity<List<VentaDTO>> obtenerVentas() {
        return ResponseEntity.ok(ventaService.obtenerVentas());
    }

    @PostMapping
    public ResponseEntity<VentaDTO> crearVenta(
            @Valid @RequestBody VentaDTO ventaDTO) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ventaService.crearVenta(ventaDTO));
    }
}