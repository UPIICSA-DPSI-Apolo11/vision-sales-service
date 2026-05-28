package upiicsa.dev.serviciovendedor.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import upiicsa.dev.serviciovendedor.entity.PerfilLaboral;

import java.util.List;
import java.util.Optional;

@Repository
public interface PerfilLaboralRepository extends JpaRepository<PerfilLaboral, Integer> {
    Optional<PerfilLaboral> findByMatricula(String matricula);
    Optional<PerfilLaboral> findBySujetoIdSujeto(Integer idSujeto);
    List<PerfilLaboral> findByRolNombreRolIgnoreCase(String nombreRol);

    @Query("""
        SELECT pl
        FROM PerfilLaboral pl
        JOIN pl.sujeto s
        JOIN EstadoUsuario eu ON eu.sujeto = s
        WHERE UPPER(pl.rol.nombreRol) = UPPER(:nombreRol)
          AND UPPER(eu.estado) = UPPER(:estadoNombre)
        ORDER BY s.idSujeto ASC
        """)
    List<PerfilLaboral> findAsesoresByRolAndEstado(String nombreRol, String estadoNombre);
}
