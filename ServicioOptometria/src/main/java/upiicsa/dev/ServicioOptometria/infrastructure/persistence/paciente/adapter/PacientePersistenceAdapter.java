package upiicsa.dev.ServicioOptometria.infrastructure.persistence.paciente.adapter;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;
import upiicsa.dev.ServicioOptometria.domain.Contacto;
import upiicsa.dev.ServicioOptometria.domain.Sujeto;
import upiicsa.dev.ServicioOptometria.domain.port.PacientePersistencePort;
import upiicsa.dev.ServicioOptometria.infrastructure.persistence.paciente.entity.ContactoEntity;
import upiicsa.dev.ServicioOptometria.infrastructure.persistence.paciente.entity.SujetoEntity;
import upiicsa.dev.ServicioOptometria.infrastructure.persistence.paciente.entity.EstatusEntregaEntity;
import upiicsa.dev.ServicioOptometria.infrastructure.persistence.paciente.repository.ContactoRepository;
import upiicsa.dev.ServicioOptometria.infrastructure.persistence.paciente.repository.SujetoRepository;
import upiicsa.dev.ServicioOptometria.infrastructure.persistence.paciente.repository.EstatusEntregaRepository;

import java.util.Optional;

@Component
public class PacientePersistenceAdapter implements PacientePersistencePort {

    private final SujetoRepository sujetoRepository;
    private final ContactoRepository contactoRepository;
    private final EstatusEntregaRepository estatusEntregaRepository;

    public PacientePersistenceAdapter(SujetoRepository sujetoRepository, ContactoRepository contactoRepository, EstatusEntregaRepository estatusEntregaRepository) {
        this.sujetoRepository = sujetoRepository;
        this.contactoRepository = contactoRepository;
        this.estatusEntregaRepository = estatusEntregaRepository;
    }

    @Override
    public Optional<Sujeto> findSujetoByCurp(String curp) {
        return sujetoRepository.findByCurp(curp).map(this::toDomain);
    }

    @Override
    public Optional<Contacto> findContactoByCorreo(String correo) {
        return contactoRepository.findByCorreo(correo).map(this::toDomain);
    }

    @Override
    public Optional<Contacto> findContactoByTelefonoCelular(String telefonoCelular) {
        return contactoRepository.findByTelefonoCelular(telefonoCelular).map(this::toDomain);
    }

    @Override
    public Sujeto saveSujeto(Sujeto sujeto) {
        SujetoEntity saved = sujetoRepository.save(toEntity(sujeto));
        return toDomain(saved);
    }

    @Override
    public Optional<Sujeto> findSujetoById(Integer idSujeto) {
        return sujetoRepository.findById(idSujeto).map(this::toDomain);
    }

    @Override
    public Page<Sujeto> searchSujetosByQuery(String query, Pageable pageable) {
        String q = query == null ? "" : query;
        Page<SujetoEntity> page = sujetoRepository.findByNombreContainingIgnoreCaseOrApellidoPaternoContainingIgnoreCaseOrApellidoMaternoContainingIgnoreCase(q, q, q, pageable);
        return page.map(this::toDomain);
    }

    @Override
    public Optional<String> findLatestEstadoPedidoByPacienteId(Integer pacienteId) {
        return estatusEntregaRepository.findLatestEstadoByPacienteId(pacienteId);
    }

    @Override
    public Optional<Contacto> findContactoBySujetoId(Integer idSujeto) {
        return contactoRepository.findBySujeto_IdSujeto(idSujeto).map(this::toDomain);
    }

    @Override
    public Contacto saveContacto(Contacto contacto) {
        ContactoEntity saved = contactoRepository.save(toEntity(contacto));
        return toDomain(saved);
    }

    @Override
    public boolean existsSujetoById(Integer idSujeto) {
        return sujetoRepository.existsById(idSujeto);
    }

    private Sujeto toDomain(SujetoEntity entity) {
        if (entity == null) {
            return null;
        }

        return new Sujeto(
                entity.getIdSujeto(),
                entity.getNombre(),
                entity.getApellidoPaterno(),
                entity.getApellidoMaterno(),
                entity.getCurp(),
                entity.getFechaNacimiento(),
                entity.getGenero(),
                entity.getIdEstatus(),
                entity.getCreadoPor(),
                entity.getFechaCreacion(),
                entity.getModificadoPor(),
                entity.getFechaModificacion()
        );
    }

    private Contacto toDomain(ContactoEntity entity) {
        if (entity == null) {
            return null;
        }

        return new Contacto(
                entity.getIdContacto(),
                toDomain(entity.getSujeto()),
                entity.getCorreo(),
                entity.getTelefonoCelular(),
                entity.getCreadoPor(),
                entity.getFechaCreacion(),
                entity.getModificadoPor(),
                entity.getFechaModificacion()
        );
    }

    private SujetoEntity toEntity(Sujeto sujeto) {
        if (sujeto == null) {
            return null;
        }

        SujetoEntity entity = new SujetoEntity();
        entity.setIdSujeto(sujeto.getIdSujeto());
        entity.setNombre(sujeto.getNombre());
        entity.setApellidoPaterno(sujeto.getApellidoPaterno());
        entity.setApellidoMaterno(sujeto.getApellidoMaterno());
        entity.setCurp(sujeto.getCurp());
        entity.setFechaNacimiento(sujeto.getFechaNacimiento());
        entity.setGenero(sujeto.getGenero());
        entity.setIdEstatus(sujeto.getIdEstatus());
        entity.setCreadoPor(sujeto.getCreadoPor());
        entity.setFechaCreacion(sujeto.getFechaCreacion());
        entity.setModificadoPor(sujeto.getModificadoPor());
        entity.setFechaModificacion(sujeto.getFechaModificacion());
        return entity;
    }

    private ContactoEntity toEntity(Contacto contacto) {
        if (contacto == null) {
            return null;
        }

        ContactoEntity entity = new ContactoEntity();
        entity.setIdContacto(contacto.getIdContacto());
        entity.setSujeto(toEntity(contacto.getSujeto()));
        entity.setCorreo(contacto.getCorreo());
        entity.setTelefonoCelular(contacto.getTelefonoCelular());
        entity.setCreadoPor(contacto.getCreadoPor());
        entity.setFechaCreacion(contacto.getFechaCreacion());
        entity.setModificadoPor(contacto.getModificadoPor());
        entity.setFechaModificacion(contacto.getFechaModificacion());
        return entity;
    }
}