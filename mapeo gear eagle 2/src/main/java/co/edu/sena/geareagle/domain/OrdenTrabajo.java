package co.edu.sena.geareagle.domain;

import co.edu.sena.geareagle.domain.enumeration.EstadoOrden;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.time.Instant;
import java.util.HashSet;
import java.util.Set;

/**
 * A OrdenTrabajo.
 */
@Entity
@Table(name = "orden_trabajo")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class OrdenTrabajo implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Column(name = "fecha", nullable = false)
    private Instant fecha;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private EstadoOrden estado;

    @ManyToOne(optional = false)
    @NotNull
    @JsonIgnoreProperties(value = { "cuenta" }, allowSetters = true)
    private Cliente cliente;

    @ManyToOne(optional = false)
    @NotNull
    private Moto moto;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "rel_orden_trabajo__mecanico",
        joinColumns = @JoinColumn(name = "orden_trabajo_id"),
        inverseJoinColumns = @JoinColumn(name = "mecanico_id")
    )
    @JsonIgnoreProperties(value = { "cuenta", "servicios", "ordenTrabajos" }, allowSetters = true)
    private Set<Mecanico> mecanicos = new HashSet<>();

    @JsonIgnoreProperties(value = { "ordenTrabajo" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "ordenTrabajo")
    private Factura factura;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public OrdenTrabajo id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Instant getFecha() {
        return this.fecha;
    }

    public OrdenTrabajo fecha(Instant fecha) {
        this.setFecha(fecha);
        return this;
    }

    public void setFecha(Instant fecha) {
        this.fecha = fecha;
    }

    public EstadoOrden getEstado() {
        return this.estado;
    }

    public OrdenTrabajo estado(EstadoOrden estado) {
        this.setEstado(estado);
        return this;
    }

    public void setEstado(EstadoOrden estado) {
        this.estado = estado;
    }

    public Cliente getCliente() {
        return this.cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public OrdenTrabajo cliente(Cliente cliente) {
        this.setCliente(cliente);
        return this;
    }

    public Moto getMoto() {
        return this.moto;
    }

    public void setMoto(Moto moto) {
        this.moto = moto;
    }

    public OrdenTrabajo moto(Moto moto) {
        this.setMoto(moto);
        return this;
    }

    public Set<Mecanico> getMecanicos() {
        return this.mecanicos;
    }

    public void setMecanicos(Set<Mecanico> mecanicos) {
        this.mecanicos = mecanicos;
    }

    public OrdenTrabajo mecanicos(Set<Mecanico> mecanicos) {
        this.setMecanicos(mecanicos);
        return this;
    }

    public OrdenTrabajo addMecanico(Mecanico mecanico) {
        this.mecanicos.add(mecanico);
        return this;
    }

    public OrdenTrabajo removeMecanico(Mecanico mecanico) {
        this.mecanicos.remove(mecanico);
        return this;
    }

    public Factura getFactura() {
        return this.factura;
    }

    public void setFactura(Factura factura) {
        if (this.factura != null) {
            this.factura.setOrdenTrabajo(null);
        }
        if (factura != null) {
            factura.setOrdenTrabajo(this);
        }
        this.factura = factura;
    }

    public OrdenTrabajo factura(Factura factura) {
        this.setFactura(factura);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof OrdenTrabajo)) {
            return false;
        }
        return getId() != null && getId().equals(((OrdenTrabajo) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "OrdenTrabajo{" +
            "id=" + getId() +
            ", fecha='" + getFecha() + "'" +
            ", estado='" + getEstado() + "'" +
            "}";
    }
}
