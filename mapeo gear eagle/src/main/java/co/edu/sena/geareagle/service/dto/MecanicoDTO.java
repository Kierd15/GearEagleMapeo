package co.edu.sena.geareagle.service.dto;

import co.edu.sena.geareagle.domain.enumeration.Estado;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * A DTO for the {@link co.edu.sena.geareagle.domain.Mecanico} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MecanicoDTO implements Serializable {

    private Long id;

    @NotNull
    private Estado estado;

    @NotNull
    private CuentaDTO cuenta;

    private Set<ServicioDTO> servicios = new HashSet<>();

    private Set<OrdenTrabajoDTO> ordenTrabajos = new HashSet<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public CuentaDTO getCuenta() {
        return cuenta;
    }

    public void setCuenta(CuentaDTO cuenta) {
        this.cuenta = cuenta;
    }

    public Set<ServicioDTO> getServicios() {
        return servicios;
    }

    public void setServicios(Set<ServicioDTO> servicios) {
        this.servicios = servicios;
    }

    public Set<OrdenTrabajoDTO> getOrdenTrabajos() {
        return ordenTrabajos;
    }

    public void setOrdenTrabajos(Set<OrdenTrabajoDTO> ordenTrabajos) {
        this.ordenTrabajos = ordenTrabajos;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MecanicoDTO)) {
            return false;
        }

        MecanicoDTO mecanicoDTO = (MecanicoDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, mecanicoDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MecanicoDTO{" +
            "id=" + getId() +
            ", estado='" + getEstado() + "'" +
            ", cuenta=" + getCuenta() +
            ", servicios=" + getServicios() +
            ", ordenTrabajos=" + getOrdenTrabajos() +
            "}";
    }
}
