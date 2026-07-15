package cl.duoc.service;

import cl.duoc.dto.VentaDTO;
import cl.duoc.entity.Venta;
import cl.duoc.repository.VentaRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class VentaService {

    private final VentaRepository ventaRepository;

    public VentaService(VentaRepository ventaRepository) {
        this.ventaRepository = ventaRepository;
    }

    public List<VentaDTO> obtenerVentas() {
        return ventaRepository.findAll()
                .stream()
                .map(this::convertirADTO)
                .collect(Collectors.toList());
    }

    public VentaDTO crearVenta(VentaDTO dto) {
        Venta venta = convertirAEntidad(dto);
        Venta guardada = ventaRepository.save(venta);
        return convertirADTO(guardada);
    }

    private VentaDTO convertirADTO(Venta venta) {
        return new VentaDTO(
                venta.getId(),
                venta.getClienteId(),
                venta.getProductoId(),
                venta.getCantidad(),
                venta.getPrecioUnitario(),
                venta.getTotal(),
                venta.getFecha(),
                venta.getEstado()
        );
    }

    private Venta convertirAEntidad(VentaDTO dto) {
        return new Venta(
                dto.getId(),
                dto.getClienteId(),
                dto.getProductoId(),
                dto.getCantidad(),
                dto.getPrecioUnitario(),
                dto.getTotal(),
                dto.getFecha(),
                dto.getEstado()
        );
    }
}