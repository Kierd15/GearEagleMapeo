package co.edu.sena.geareagle.service.dto;

import co.edu.sena.geareagle.domain.enumeration.Estado;
import jakarta.validation.constraints.*;
import java.io.Serializable;
import java.util.Objects;

/**
 * A DTO for the {@link co.edu.sena.geareagle.domain.TipoDocumento} entity.
 */
@SuppressWarnings("common-java:DuplicatedBlocks")
public class TipoDocumentoDTO implements Serializable {

    private Long id;

    @NotNull
    private Estado estado;

    @NotNull
    @Size(max = 40)
    private String nombreDocumento;

    @NotNull
    @Size(max = 10)
    private String sigla;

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

    public String getNombreDocumento() {
        return nombreDocumento;
    }

    public void setNombreDocumento(String nombreDocumento) {
        this.nombreDocumento = nombreDocumento;
    }

    public String getSigla() {
        return sigla;
    }

    public void setSigla(String sigla) {
        this.sigla = sigla;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof TipoDocumentoDTO)) {
            return false;
        }

        TipoDocumentoDTO tipoDocumentoDTO = (TipoDocumentoDTO) o;
        if (this.id == null) {
            return false;
        }
        return Objects.equals(this.id, tipoDocumentoDTO.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(this.id);
    }

    // prettier-ignore
    @Override
    public String toString() {
        return "TipoDocumentoDTO{" +
            "id=" + getId() +
            ", estado='" + getEstado() + "'" +
            ", nombreDocumento='" + getNombreDocumento() + "'" +
            ", sigla='" + getSigla() + "'" +
            "}";
    }
}
