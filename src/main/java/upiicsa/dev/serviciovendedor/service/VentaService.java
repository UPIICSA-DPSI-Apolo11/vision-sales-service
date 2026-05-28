package upiicsa.dev.serviciovendedor.service;

import upiicsa.dev.serviciovendedor.dto.VentaRequestDTO;
import upiicsa.dev.serviciovendedor.dto.VentaResponseDTO;
import java.util.List;

public interface VentaService {
    VentaResponseDTO crear(VentaRequestDTO request);
    VentaResponseDTO obtenerPorId(Integer id);
    List<VentaResponseDTO> obtenerTodas();
    VentaResponseDTO actualizar(Integer id, VentaRequestDTO request);
    void eliminar(Integer id);
    List<VentaResponseDTO> obtenerPorPaciente(Integer idPaciente);
    List<VentaResponseDTO> obtenerPorAsesor(Integer idAsesor);
    List<VentaResponseDTO> obtenerPorEstadoPago(String estadoPago);
}
