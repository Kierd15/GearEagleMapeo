package co.edu.sena.geareagle.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

/**
 * A DTO for the {@link co.edu.sena.geareagle.domain.OrdenTrabajoServicio} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class OrdenTrabajoServicioDTO implements Serializable {

    private Long id;

    @NotNull
    private Integer cantidad;

    @NotNull
    private BigDecimal precioUnitario;

    @NotNull
    private OrdenTrabajoDTO ordenTrabajo;

    @NotNull
    private ServicioDTO servicio;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(BigDecimal precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public OrdenTrabajoDTO getOrdenTrabajo() {
        return ordenTrabajo;
    }

    public void setOrdenTrabajo(OrdenTrabajoDTO ordenTrabajo) {
        this.ordenTrabajo = ordenTrabajo;
    }

    public ServicioDTO getServicio() {
        return servicio;
    }

    public void setServicio(ServicioDTO servicio) {
        this.servicio = servicio;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OrdenTrabajoServicioDTO)) {
            return false;
        }

        OrdenTrabajoServicioDTO ordenTrabajoServicioDTO = (OrdenTrabajoServicioDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, ordenTrabajoServicioDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "OrdenTrabajoServicioDTO{" +
            "id=" + getId() +
            ", cantidad=" + getCantidad() +
            ", precioUnitario=" + getPrecioUnitario() +
            ", ordenTrabajo=" + getOrdenTrabajo() +
            ", servicio=" + getServicio() +
            "}";
    }
}
