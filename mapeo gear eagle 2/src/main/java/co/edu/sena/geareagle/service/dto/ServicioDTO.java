package co.edu.sena.geareagle.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * A DTO for the {@link co.edu.sena.geareagle.domain.Servicio} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ServicioDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 100)
    private String nombreServicio;

    @NotNull
    @Size(max = 255)
    private String descripcion;

    @NotNull
    private BigDecimal precioBase;

    @NotNull
    private Integer duracionEstimado;

    private Set<MecanicoDTO> mecanicos = new HashSet<>();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombreServicio() {
        return nombreServicio;
    }

    public void setNombreServicio(String nombreServicio) {
        this.nombreServicio = nombreServicio;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getPrecioBase() {
        return precioBase;
    }

    public void setPrecioBase(BigDecimal precioBase) {
        this.precioBase = precioBase;
    }

    public Integer getDuracionEstimado() {
        return duracionEstimado;
    }

    public void setDuracionEstimado(Integer duracionEstimado) {
        this.duracionEstimado = duracionEstimado;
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
        if (!(o instanceof ServicioDTO)) {
            return false;
        }

        ServicioDTO servicioDTO = (ServicioDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, servicioDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ServicioDTO{" +
            "id=" + getId() +
            ", nombreServicio='" + getNombreServicio() + "'" +
            ", descripcion='" + getDescripcion() + "'" +
            ", precioBase=" + getPrecioBase() +
            ", duracionEstimado=" + getDuracionEstimado() +
            ", mecanicos=" + getMecanicos() +
            "}";
    }
}
