package co.edu.sena.geareagle.service.dto;

import co.edu.sena.geareagle.domain.enumeration.Estado;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link co.edu.sena.geareagle.domain.ClienteMoto} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class ClienteMotoDTO implements Serializable {

    private Long id;

    @NotNull
    private Estado estado;

    @NotNull
    private ClienteDTO cliente;

    @NotNull
    private MotoDTO moto;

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

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof ClienteMotoDTO)) {
            return false;
        }

        ClienteMotoDTO clienteMotoDTO = (ClienteMotoDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, clienteMotoDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "ClienteMotoDTO{" +
            "id=" + getId() +
            ", estado='" + getEstado() + "'" +
            ", cliente=" + getCliente() +
            ", moto=" + getMoto() +
            "}";
    }
}
