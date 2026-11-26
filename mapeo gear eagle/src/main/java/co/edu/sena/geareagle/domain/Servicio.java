package co.edu.sena.geareagle.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Set;

/**
 * A Servicio.
 */
@Entity
@Table(name = "servicio")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Servicio implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 100)
    @Column(name = "nombre_servicio", length = 100, nullable = false)
    private String nombreServicio;

    @NotNull
    @Size(max = 255)
    @Column(name = "descripcion", length = 255, nullable = false)
    private String descripcion;

    @NotNull
    @Column(name = "precio_base", precision = 21, scale = 2, nullable = false)
    private BigDecimal precioBase;

    @NotNull
    @Column(name = "duracion_estimado", nullable = false)
    private Integer duracionEstimado;

    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "servicios")
    @JsonIgnoreProperties(value = { "cuenta", "servicios", "ordenTrabajos" }, allowSetters = true)
    private Set<Mecanico> mecanicos = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Servicio id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombreServicio() {
        return this.nombreServicio;
    }

    public Servicio nombreServicio(String nombreServicio) {
        this.setNombreServicio(nombreServicio);
        return this;
    }

    public void setNombreServicio(String nombreServicio) {
        this.nombreServicio = nombreServicio;
    }

    public String getDescripcion() {
        return this.descripcion;
    }

    public Servicio descripcion(String descripcion) {
        this.setDescripcion(descripcion);
        return this;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public BigDecimal getPrecioBase() {
        return this.precioBase;
    }

    public Servicio precioBase(BigDecimal precioBase) {
        this.setPrecioBase(precioBase);
        return this;
    }

    public void setPrecioBase(BigDecimal precioBase) {
        this.precioBase = precioBase;
    }

    public Integer getDuracionEstimado() {
        return this.duracionEstimado;
    }

    public Servicio duracionEstimado(Integer duracionEstimado) {
        this.setDuracionEstimado(duracionEstimado);
        return this;
    }

    public void setDuracionEstimado(Integer duracionEstimado) {
        this.duracionEstimado = duracionEstimado;
    }

    public Set<Mecanico> getMecanicos() {
        return this.mecanicos;
    }

    public void setMecanicos(Set<Mecanico> mecanicos) {
        if (this.mecanicos != null) {
            this.mecanicos.forEach(i -> i.removeServicio(this));
        }
        if (mecanicos != null) {
            mecanicos.forEach(i -> i.addServicio(this));
        }
        this.mecanicos = mecanicos;
    }

    public Servicio mecanicos(Set<Mecanico> mecanicos) {
        this.setMecanicos(mecanicos);
        return this;
    }

    public Servicio addMecanico(Mecanico mecanico) {
        this.mecanicos.add(mecanico);
        mecanico.getServicios().add(this);
        return this;
    }

    public Servicio removeMecanico(Mecanico mecanico) {
        this.mecanicos.remove(mecanico);
        mecanico.getServicios().remove(this);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Servicio)) {
            return false;
        }
        return getId() != null && getId().equals(((Servicio) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Servicio{" +
            "id=" + getId() +
            ", nombreServicio='" + getNombreServicio() + "'" +
            ", descripcion='" + getDescripcion() + "'" +
            ", precioBase=" + getPrecioBase() +
            ", duracionEstimado=" + getDuracionEstimado() +
            "}";
    }
}
