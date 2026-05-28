package upiicsa.dev.serviciovendedor.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import upiicsa.dev.serviciovendedor.dto.VentaRequestDTO;
import upiicsa.dev.serviciovendedor.dto.VentaResponseDTO;
import upiicsa.dev.serviciovendedor.entity.VentaEncabezado;
import upiicsa.dev.serviciovendedor.repository.VentaEncabezadoRepository;
import upiicsa.dev.serviciovendedor.repository.SujetoRepository;
import upiicsa.dev.serviciovendedor.service.VentaService;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class VentaServiceImpl implements VentaService {
    private final VentaEncabezadoRepository ventaRepository;
    private final SujetoRepository sujetoRepository;
    private final DateTimeFormatter dateFormatter = DateTimeFormatter.ISO_LOCAL_DATE_TIME;

    @Override
    public VentaResponseDTO crear(VentaRequestDTO request) {
        VentaEncabezado venta = VentaEncabezado.builder()
                .sujetoPaciente(sujetoRepository.findById(request.getIdSujetoPaciente())
                    .orElseThrow(() -> new RuntimeException("Paciente no encontrado")))
                .suetoAsesor(sujetoRepository.findById(request.getIdSuetoAsesor())
                    .orElseThrow(() -> new RuntimeException("Asesor no encontrado")))
                .idAsignacion(request.getIdAsignacion())
                .totalVenta(request.getTotalVenta())
                .montoPagado(request.getMontoPagado() != null ? request.getMontoPagado() : BigDecimal.ZERO)
                .saldoPendiente(request.getTotalVenta().subtract(
                    request.getMontoPagado() != null ? request.getMontoPagado() : BigDecimal.ZERO))
                .estadoPago(request.getEstadoPago() != null ? request.getEstadoPago() : "ANTICIPO")
                .creadoPor("SYSTEM")
                .fechaCreacion(LocalDateTime.now())
                .build();

        VentaEncabezado saved = ventaRepository.save(venta);
        return mapToResponseDTO(saved);
    }

    @Override
    public VentaResponseDTO obtenerPorId(Integer id) {
        return ventaRepository.findById(id)
                .map(this::mapToResponseDTO)
                .orElseThrow(() -> new RuntimeException("Venta no encontrada"));
    }

    @Override
    public List<VentaResponseDTO> obtenerTodas() {
        return ventaRepository.findAll().stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public VentaResponseDTO actualizar(Integer id, VentaRequestDTO request) {
        VentaEncabezado venta = ventaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Venta no encontrada"));

        venta.setTotalVenta(request.getTotalVenta());
        venta.setMontoPagado(request.getMontoPagado());
        venta.setSaldoPendiente(request.getTotalVenta().subtract(request.getMontoPagado()));
        venta.setEstadoPago(request.getEstadoPago());

        VentaEncabezado updated = ventaRepository.save(venta);
        return mapToResponseDTO(updated);
    }

    @Override
    public void eliminar(Integer id) {
        ventaRepository.deleteById(id);
    }

    @Override
    public List<VentaResponseDTO> obtenerPorPaciente(Integer idPaciente) {
        return ventaRepository.findBySujetoPacienteIdSujeto(idPaciente).stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<VentaResponseDTO> obtenerPorAsesor(Integer idAsesor) {
        return ventaRepository.findBySuetoAsesorIdSujeto(idAsesor).stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    @Override
    public List<VentaResponseDTO> obtenerPorEstadoPago(String estadoPago) {
        return ventaRepository.findByEstadoPago(estadoPago).stream()
                .map(this::mapToResponseDTO)
                .collect(Collectors.toList());
    }

    private VentaResponseDTO mapToResponseDTO(VentaEncabezado venta) {
        return VentaResponseDTO.builder()
                .idVenta(venta.getIdVenta())
                .idSujetoPaciente(venta.getSujetoPaciente().getIdSujeto())
                .idSuetoAsesor(venta.getSuetoAsesor().getIdSujeto())
                .totalVenta(venta.getTotalVenta())
                .montoPagado(venta.getMontoPagado())
                .saldoPendiente(venta.getSaldoPendiente())
                .estadoPago(venta.getEstadoPago())
                .fechaCreacion(venta.getFechaCreacion().format(dateFormatter))
                .build();
    }
}
