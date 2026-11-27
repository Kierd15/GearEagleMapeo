package co.edu.sena.geareagle.service.dto;

import co.edu.sena.geareagle.domain.enumeration.EstadoOrden;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * A DTO for the {@link co.edu.sena.geareagle.domain.OrdenTrabajo} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class OrdenTrabajoDTO implements Serializable {

    private Long id;

    @NotNull
    private Instant fecha;

    @NotNull
    private EstadoOrden estado;

    @NotNull
    private ClienteDTO cliente;

    @NotNull
    private MotoDTO moto;

    private Set<MecanicoDTO> mecanicos = new HashSet<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getFecha() {
        return fecha;
    }

    public void setFecha(Instant fecha) {
        this.fecha = fecha;
    }

    public EstadoOrden getEstado() {
        return estado;
    }

    public void setEstado(EstadoOrden estado) {
        this.estado = estado;
    }

    public ClienteDTO getCliente() {
        return cliente;
    }

    public void setCliente(ClienteDTO cliente) {
        this.cliente = cliente;
    }

    public MotoDTO getMoto() {
        return moto;
    }

    public void setMoto(MotoDTO moto) {
        this.moto = moto;
    }

    public Set<MecanicoDTO> getMecanicos() {
        return mecanicos;
    }

    public void setMecanicos(Set<MecanicoDTO> mecanicos) {
        this.mecanicos = mecanicos;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OrdenTrabajoDTO)) {
            return false;
        }

        OrdenTrabajoDTO ordenTrabajoDTO = (OrdenTrabajoDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, ordenTrabajoDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "OrdenTrabajoDTO{" +
            "id=" + getId() +
            ", fecha='" + getFecha() + "'" +
            ", estado='" + getEstado() + "'" +
            ", cliente=" + getCliente() +
            ", moto=" + getMoto() +
            ", mecanicos=" + getMecanicos() +
            "}";
    }
}
