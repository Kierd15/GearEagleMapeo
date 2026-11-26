package co.edu.sena.geareagle.service.dto;

import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link co.edu.sena.geareagle.domain.Moto} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class MotoDTO implements Serializable {

    private Long id;

    @NotNull
    @Size(max = 10)
    private String placa;

    @NotNull
    @Size(max = 50)
    private String marca;

    @NotNull
    @Size(max = 50)
    private String modelo;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getPlaca() {
        return placa;
    }

    public void setPlaca(String placa) {
        this.placa = placa;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof MotoDTO)) {
            return false;
        }

        MotoDTO motoDTO = (MotoDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, motoDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "MotoDTO{" +
            "id=" + getId() +
            ", placa='" + getPlaca() + "'" +
            ", marca='" + getMarca() + "'" +
            ", modelo='" + getModelo() + "'" +
            "}";
    }
}
