package upiicsa.dev.ServicioOptometria.infrastructure.persistence.paciente.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EstatusEntregaRepository {

    @Query(value = "SELECT ee.Estado FROM Estatus_Entrega ee JOIN Venta_Encabezado ve ON ee.ID_Venta = ve.ID_Venta WHERE ve.ID_Sujeto_Paciente = :pacienteId ORDER BY ee.Fecha_Actualizacion DESC LIMIT 1", nativeQuery = true)
    Optional<String> findLatestEstadoByPacienteId(@Param("pacienteId") Integer pacienteId);
}