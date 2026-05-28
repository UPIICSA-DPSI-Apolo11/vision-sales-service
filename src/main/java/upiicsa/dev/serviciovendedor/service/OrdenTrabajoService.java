package upiicsa.dev.serviciovendedor.service;

import upiicsa.dev.serviciovendedor.dto.OrdenTrabajoRequestDTO;
import upiicsa.dev.serviciovendedor.dto.OrdenTrabajoResponseDTO;
import java.util.List;

public interface OrdenTrabajoService {
    OrdenTrabajoResponseDTO crear(OrdenTrabajoRequestDTO request);
    OrdenTrabajoResponseDTO obtenerPorId(Integer id);
    List<OrdenTrabajoResponseDTO> obtenerTodas();
    OrdenTrabajoResponseDTO actualizar(Integer id, OrdenTrabajoRequestDTO request);
    void eliminar(Integer id);
    List<OrdenTrabajoResponseDTO> obtenerPorEstado(String estado);
    List<OrdenTrabajoResponseDTO> obtenerPorVenta(Integer idVenta);
}
