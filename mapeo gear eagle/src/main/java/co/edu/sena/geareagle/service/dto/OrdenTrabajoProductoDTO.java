package co.edu.sena.geareagle.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Objects;

/**
 * A DTO for the {@link co.edu.sena.geareagle.domain.OrdenTrabajoProducto} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class OrdenTrabajoProductoDTO implements Serializable {

    private Long id;

    @NotNull
    private Integer cantidad;

    @NotNull
    private BigDecimal precioUnitario;

    @NotNull
    private OrdenTrabajoDTO ordenTrabajo;

    @NotNull
    private ProductoDTO producto;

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

    public ProductoDTO getProducto() {
        return producto;
    }

    public void setProducto(ProductoDTO producto) {
        this.producto = producto;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OrdenTrabajoProductoDTO)) {
            return false;
        }

        OrdenTrabajoProductoDTO ordenTrabajoProductoDTO = (OrdenTrabajoProductoDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, ordenTrabajoProductoDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "OrdenTrabajoProductoDTO{" +
            "id=" + getId() +
            ", cantidad=" + getCantidad() +
            ", precioUnitario=" + getPrecioUnitario() +
            ", ordenTrabajo=" + getOrdenTrabajo() +
            ", producto=" + getProducto() +
            "}";
    }
}
