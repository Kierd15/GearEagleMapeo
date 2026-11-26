package co.edu.sena.geareagle.domain;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import java.io.Serial;
import java.io.Serializable;

/**
 * A Cuenta.
 */
@Entity
@Table(name = "cuenta")
@SuppressWarnings("common-java:DuplicatedBlocks")
public class Cuenta implements Serializable {

    @Serial
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "sequenceGenerator")
    @SequenceGenerator(name = "sequenceGenerator")
    @Column(name = "id")
    private Long id;

    @NotNull
    @Size(max = 100)
    @Column(name = "primer_nombre", length = 100, nullable = false)
    private String primerNombre;

    @Size(max = 100)
    @Column(name = "segundo_nombre", length = 100)
    private String segundoNombre;

    @NotNull
    @Size(max = 100)
    @Column(name = "primer_apellido", length = 100, nullable = false)
    private String primerApellido;

    @Size(max = 100)
    @Column(name = "segundo_apellido", length = 100)
    private String segundoApellido;

    @NotNull
    @Size(max = 20)
    @Column(name = "numero_identificacion", length = 20, nullable = false, unique = true)
    private String numeroIdentificacion;

    @NotNull
    @Size(max = 20)
    @Column(name = "telefono", length = 20, nullable = false)
    private String telefono;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(unique = true)
    private User user;

    @ManyToOne(optional = false)
    @NotNull
    private TipoDocumento tipoDocumento;

    @JsonIgnoreProperties(value = { "cuenta" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "cuenta")
    private Cliente cliente;

    @JsonIgnoreProperties(value = { "cuenta", "servicios", "ordenTrabajos" }, allowSetters = true)
    @OneToOne(fetch = FetchType.LAZY, mappedBy = "cuenta")
    private Mecanico mecanico;

    // jhipster-needle-entity-add-field - JHipster will add fields here

    public Long getId() {
        return this.id;
    }

    public Cuenta id(Long id) {
        this.setId(id);
        return this;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPrimerNombre() {
        return this.primerNombre;
    }

    public Cuenta primerNombre(String primerNombre) {
        this.setPrimerNombre(primerNombre);
        return this;
    }

    public void setPrimerNombre(String primerNombre) {
        this.primerNombre = primerNombre;
    }

    public String getSegundoNombre() {
        return this.segundoNombre;
    }

    public Cuenta segundoNombre(String segundoNombre) {
        this.setSegundoNombre(segundoNombre);
        return this;
    }

    public void setSegundoNombre(String segundoNombre) {
        this.segundoNombre = segundoNombre;
    }

    public String getPrimerApellido() {
        return this.primerApellido;
    }

    public Cuenta primerApellido(String primerApellido) {
        this.setPrimerApellido(primerApellido);
        return this;
    }

    public void setPrimerApellido(String primerApellido) {
        this.primerApellido = primerApellido;
    }

    public String getSegundoApellido() {
        return this.segundoApellido;
    }

    public Cuenta segundoApellido(String segundoApellido) {
        this.setSegundoApellido(segundoApellido);
        return this;
    }

    public void setSegundoApellido(String segundoApellido) {
        this.segundoApellido = segundoApellido;
    }

    public String getNumeroIdentificacion() {
        return this.numeroIdentificacion;
    }

    public Cuenta numeroIdentificacion(String numeroIdentificacion) {
        this.setNumeroIdentificacion(numeroIdentificacion);
        return this;
    }

    public void setNumeroIdentificacion(String numeroIdentificacion) {
        this.numeroIdentificacion = numeroIdentificacion;
    }

    public String getTelefono() {
        return this.telefono;
    }

    public Cuenta telefono(String telefono) {
        this.setTelefono(telefono);
        return this;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public User getUser() {
        return this.user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Cuenta user(User user) {
        this.setUser(user);
        return this;
    }

    public TipoDocumento getTipoDocumento() {
        return this.tipoDocumento;
    }

    public void setTipoDocumento(TipoDocumento tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public Cuenta tipoDocumento(TipoDocumento tipoDocumento) {
        this.setTipoDocumento(tipoDocumento);
        return this;
    }

    public Cliente getCliente() {
        return this.cliente;
    }

    public void setCliente(Cliente cliente) {
        if (this.cliente != null) {
            this.cliente.setCuenta(null);
        }
        if (cliente != null) {
            cliente.setCuenta(this);
        }
        this.cliente = cliente;
    }

    public Cuenta cliente(Cliente cliente) {
        this.setCliente(cliente);
        return this;
    }

    public Mecanico getMecanico() {
        return this.mecanico;
    }

    public void setMecanico(Mecanico mecanico) {
        if (this.mecanico != null) {
            this.mecanico.setCuenta(null);
        }
        if (mecanico != null) {
            mecanico.setCuenta(this);
        }
        this.mecanico = mecanico;
    }

    public Cuenta mecanico(Mecanico mecanico) {
        this.setMecanico(mecanico);
        return this;
    }

    // jhipster-needle-entity-add-getters-setters - JHipster will add getters and setters here

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Cuenta)) {
            return false;
        }
        return getId() != null && getId().equals(((Cuenta) o).getId());
    }

    @Override
    public int hashCode() {
        // see https://vladmihalcea.com/how-to-implement-equals-and-hashcode-using-the-jpa-entity-identifier/
        return getClass().hashCode();
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "Cuenta{" +
            "id=" + getId() +
            ", primerNombre='" + getPrimerNombre() + "'" +
            ", segundoNombre='" + getSegundoNombre() + "'" +
            ", primerApellido='" + getPrimerApellido() + "'" +
            ", segundoApellido='" + getSegundoApellido() + "'" +
            ", numeroIdentificacion='" + getNumeroIdentificacion() + "'" +
            ", telefono='" + getTelefono() + "'" +
            "}";
    }
}
