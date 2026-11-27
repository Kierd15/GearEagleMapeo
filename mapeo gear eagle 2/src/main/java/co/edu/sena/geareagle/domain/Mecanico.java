package co.edu.sena.geareagle.domain;

import co.edu.sena.geareagle.domain.enumeration.Estado;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

/**
 * A Mecanico.
 */
@Entity
@Table(name = "mecanico")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Mecanico implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "estado", nullable = false)
    private Estado estado;

    @JsonIgnoreProperties(value = { "user", "tipoDocumento", "cliente", "mecanico" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @NotNull
    @JoinColumn(unique = true)
    private Cuenta cuenta;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "rel_mecanico__servicio",
        joinColumns = @JoinColumn(name = "mecanico_id"),
        inverseJoinColumns = @JoinColumn(name = "servicio_id")
    )
    @JsonIgnoreProperties(value = { "mecanicos" }, allowSetters = true)
    private Set<Servicio> servicios = new HashSet<>();

    @ManyToMany(fetch = FetchType.LAZY, mappedBy = "mecanicos")
    @JsonIgnoreProperties(value = { "cliente", "moto", "mecanicos", "factura" }, allowSetters = true)
    private Set<OrdenTrabajo> ordenTrabajos = new HashSet<>();

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Mecanico id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Estado getEstado() {
        return this.estado;
    }

    public Mecanico estado(Estado estado) {
        this.setEstado(estado);
        return this;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public Cuenta getCuenta() {
        return this.cuenta;
    }

    public void setCuenta(Cuenta cuenta) {
        this.cuenta = cuenta;
    }

    public Mecanico cuenta(Cuenta cuenta) {
        this.setCuenta(cuenta);
        return this;
    }

    public Set<Servicio> getServicios() {
        return this.servicios;
    }

    public void setServicios(Set<Servicio> servicios) {
        this.servicios = servicios;
    }

    public Mecanico servicios(Set<Servicio> servicios) {
        this.setServicios(servicios);
        return this;
    }

    public Mecanico addServicio(Servicio servicio) {
        this.servicios.add(servicio);
        return this;
    }

    public Mecanico removeServicio(Servicio servicio) {
        this.servicios.remove(servicio);
        return this;
    }

    public Set<OrdenTrabajo> getOrdenTrabajos() {
        return this.ordenTrabajos;
    }

    public void setOrdenTrabajos(Set<OrdenTrabajo> ordenTrabajos) {
        if (this.ordenTrabajos != null) {
            this.ordenTrabajos.forEach(i -> i.removeMecanico(this));
        }
        if (ordenTrabajos != null) {
            ordenTrabajos.forEach(i -> i.addMecanico(this));
        }
        this.ordenTrabajos = ordenTrabajos;
    }

    public Mecanico ordenTrabajos(Set<OrdenTrabajo> ordenTrabajos) {
        this.setOrdenTrabajos(ordenTrabajos);
        return this;
    }

    public Mecanico addOrdenTrabajo(OrdenTrabajo ordenTrabajo) {
        this.ordenTrabajos.add(ordenTrabajo);
        ordenTrabajo.getMecanicos().add(this);
        return this;
    }

    public Mecanico removeOrdenTrabajo(OrdenTrabajo ordenTrabajo) {
        this.ordenTrabajos.remove(ordenTrabajo);
        ordenTrabajo.getMecanicos().remove(this);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Mecanico)) {
            return false;
        }
        return getId() != null && getId().equals(((Mecanico) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Mecanico{" +
            "id=" + getId() +
            ", estado='" + getEstado() + "'" +
            "}";
    }
}
