package co.edu.sena.geareagle.web.rest;

import co.edu.sena.geareagle.repository.MotoRepository;
import co.edu.sena.geareagle.security.AuthoritiesConstants;
import co.edu.sena.geareagle.service.MotoService;
import co.edu.sena.geareagle.service.dto.MotoDTO;
import co.edu.sena.geareagle.web.rest.errors.BadRequestAlertException;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import tech.jhipster.web.util.HeaderUtil;
import tech.jhipster.web.util.PaginationUtil;
import tech.jhipster.web.util.ResponseUtil;

/**
 * REST controller for managing {@link co.edu.sena.geareagle.domain.Moto}.
 */
@RestController
@RequestMapping("/api/motos")
public class MotoResource {

    private static final Logger LOG = LoggerFactory.getLogger(MotoResource.class);

    private static final String ENTITY_NAME = "moto";

    @Value("${jhipster.clientApp.name:geareagle}")
    private String applicationName;

    private final MotoService motoService;

    private final MotoRepository motoRepository;

    public MotoResource(MotoService motoService, MotoRepository motoRepository) {
        this.motoService = motoService;
        this.motoRepository = motoRepository;
    }

    /**
     * {@code POST  /motos} : Create a new moto.
     *
     * @param motoDTO the motoDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new motoDTO, or with status {@code 400 (Bad Request)} if the moto already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    @PreAuthorize("hasAnyAuthority('" + AuthoritiesConstants.ADMIN + "', '" + AuthoritiesConstants.ALMACENISTA + "')")
    public ResponseEntity<MotoDTO> createMoto(@Valid @RequestBody MotoDTO motoDTO) throws URISyntaxException {
        LOG.debug("REST request to save Moto : {}", motoDTO);
        if (motoDTO.getId() != null) {
            throw new BadRequestAlertException("A new moto cannot already have an ID", ENTITY_NAME, "idexists");
        }
        motoDTO = motoService.save(motoDTO);
        return ResponseEntity.created(new URI("/api/motos/" + motoDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, motoDTO.getId().toString()))
            .body(motoDTO);
    }

    /**
     * {@code PUT  /motos/:id} : Updates an existing moto.
     *
     * @param id the id of the motoDTO to save.
     * @param motoDTO the motoDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated motoDTO,
     * or with status {@code 400 (Bad Request)} if the motoDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the motoDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('" + AuthoritiesConstants.ADMIN + "', '" + AuthoritiesConstants.ALMACENISTA + "')")
    public ResponseEntity<MotoDTO> updateMoto(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody MotoDTO motoDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update Moto : {}, {}", id, motoDTO);
        if (motoDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, motoDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!motoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        motoDTO = motoService.update(motoDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, motoDTO.getId().toString()))
            .body(motoDTO);
    }

    /**
     * {@code PATCH  /motos/:id} : Partial updates given fields of an existing moto, field will ignore if it is null
     *
     * @param id the id of the motoDTO to save.
     * @param motoDTO the motoDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated motoDTO,
     * or with status {@code 400 (Bad Request)} if the motoDTO is not valid,
     * or with status {@code 404 (Not Found)} if the motoDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the motoDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    @PreAuthorize("hasAnyAuthority('" + AuthoritiesConstants.ADMIN + "', '" + AuthoritiesConstants.ALMACENISTA + "')")
    public ResponseEntity<MotoDTO> partialUpdateMoto(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody MotoDTO motoDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update Moto : {}, {}", id, motoDTO);
        if (motoDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, motoDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!motoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<MotoDTO> result = motoService.partialUpdate(motoDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, motoDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /motos} : get all the Motos.
     *
     * @param pageable the pagination information.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Motos in body.
     */
    @GetMapping("")
    @PreAuthorize("hasAnyAuthority('" + AuthoritiesConstants.ADMIN + "', '" + AuthoritiesConstants.ALMACENISTA + "', '" + AuthoritiesConstants.MECANICO + "')")
    public ResponseEntity<List<MotoDTO>> getAllMotos(@org.springdoc.core.annotations.ParameterObject Pageable pageable) {
        LOG.debug("REST request to get a page of Motos");
        Page<MotoDTO> page = motoService.findAll(pageable);
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /motos/:id} : get the "id" moto.
     *
     * @param id the id of the motoDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the motoDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('" + AuthoritiesConstants.ADMIN + "', '" + AuthoritiesConstants.ALMACENISTA + "', '" + AuthoritiesConstants.MECANICO + "')")
    public ResponseEntity<MotoDTO> getMoto(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Moto : {}", id);
        Optional<MotoDTO> motoDTO = motoService.findOne(id);
        return ResponseUtil.wrapOrNotFound(motoDTO);
    }

    /**
     * {@code DELETE  /motos/:id} : delete the "id" moto.
     *
     * @param id the id of the motoDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('" + AuthoritiesConstants.ADMIN + "')")
    public ResponseEntity<Void> deleteMoto(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Moto : {}", id);
        motoService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
            .build();
    }
}
