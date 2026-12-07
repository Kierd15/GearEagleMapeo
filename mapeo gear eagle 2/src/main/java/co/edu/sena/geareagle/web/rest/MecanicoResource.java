package co.edu.sena.geareagle.web.rest;

import co.edu.sena.geareagle.repository.MecanicoRepository;
import co.edu.sena.geareagle.security.AuthoritiesConstants;
import co.edu.sena.geareagle.service.MecanicoService;
import co.edu.sena.geareagle.service.dto.MecanicoDTO;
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
 * REST controller for managing {@link co.edu.sena.geareagle.domain.Mecanico}.
 */
@RestController
@RequestMapping("/api/mecanicos")
public class MecanicoResource {

    private static final Logger LOG = LoggerFactory.getLogger(MecanicoResource.class);

    private static final String ENTITY_NAME = "mecanico";

    @Value("${jhipster.clientApp.name:geareagle}")
    private String applicationName;

    private final MecanicoService mecanicoService;

    private final MecanicoRepository mecanicoRepository;

    public MecanicoResource(MecanicoService mecanicoService, MecanicoRepository mecanicoRepository) {
        this.mecanicoService = mecanicoService;
        this.mecanicoRepository = mecanicoRepository;
    }

    /**
     * {@code POST  /mecanicos} : Create a new mecanico.
     *
     * @param mecanicoDTO the mecanicoDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new mecanicoDTO, or with status {@code 400 (Bad Request)} if the mecanico already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    @PreAuthorize("hasAnyAuthority('" + AuthoritiesConstants.ADMIN + "')")
    public ResponseEntity<MecanicoDTO> createMecanico(@Valid @RequestBody MecanicoDTO mecanicoDTO) throws URISyntaxException {
        LOG.debug("REST request to save Mecanico : {}", mecanicoDTO);
        if (mecanicoDTO.getId() != null) {
            throw new BadRequestAlertException("A new mecanico cannot already have an ID", ENTITY_NAME, "idexists");
        }
        mecanicoDTO = mecanicoService.save(mecanicoDTO);
        return ResponseEntity.created(new URI("/api/mecanicos/" + mecanicoDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, mecanicoDTO.getId().toString()))
            .body(mecanicoDTO);
    }

    /**
     * {@code PUT  /mecanicos/:id} : Updates an existing mecanico.
     *
     * @param id the id of the mecanicoDTO to save.
     * @param mecanicoDTO the mecanicoDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated mecanicoDTO,
     * or with status {@code 400 (Bad Request)} if the mecanicoDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the mecanicoDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('" + AuthoritiesConstants.ADMIN + "')")
    public ResponseEntity<MecanicoDTO> updateMecanico(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody MecanicoDTO mecanicoDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update Mecanico : {}, {}", id, mecanicoDTO);
        if (mecanicoDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, mecanicoDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!mecanicoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        mecanicoDTO = mecanicoService.update(mecanicoDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, mecanicoDTO.getId().toString()))
            .body(mecanicoDTO);
    }

    /**
     * {@code PATCH  /mecanicos/:id} : Partial updates given fields of an existing mecanico, field will ignore if it is null
     *
     * @param id the id of the mecanicoDTO to save.
     * @param mecanicoDTO the mecanicoDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated mecanicoDTO,
     * or with status {@code 400 (Bad Request)} if the mecanicoDTO is not valid,
     * or with status {@code 404 (Not Found)} if the mecanicoDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the mecanicoDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    @PreAuthorize("hasAnyAuthority('" + AuthoritiesConstants.ADMIN + "')")
    public ResponseEntity<MecanicoDTO> partialUpdateMecanico(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody MecanicoDTO mecanicoDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update Mecanico : {}, {}", id, mecanicoDTO);
        if (mecanicoDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, mecanicoDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!mecanicoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<MecanicoDTO> result = mecanicoService.partialUpdate(mecanicoDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, mecanicoDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /mecanicos} : get all the Mecanicos.
     *
     * @param pageable the pagination information.
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Mecanicos in body.
     */
    @GetMapping("")
    @PreAuthorize("hasAnyAuthority('" + AuthoritiesConstants.ADMIN + "', '" + AuthoritiesConstants.ALMACENISTA + "')")
    public ResponseEntity<List<MecanicoDTO>> getAllMecanicos(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get a page of Mecanicos");
        Page<MecanicoDTO> page;
        if (eagerload) {
            page = mecanicoService.findAllWithEagerRelationships(pageable);
        } else {
            page = mecanicoService.findAll(pageable);
        }
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /mecanicos/:id} : get the "id" mecanico.
     *
     * @param id the id of the mecanicoDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the mecanicoDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('" + AuthoritiesConstants.ADMIN + "', '" + AuthoritiesConstants.ALMACENISTA + "')")
    public ResponseEntity<MecanicoDTO> getMecanico(@PathVariable("id") Long id) {
        LOG.debug("REST request to get Mecanico : {}", id);
        Optional<MecanicoDTO> mecanicoDTO = mecanicoService.findOne(id);
        return ResponseUtil.wrapOrNotFound(mecanicoDTO);
    }

    /**
     * {@code DELETE  /mecanicos/:id} : delete the "id" mecanico.
     *
     * @param id the id of the mecanicoDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('" + AuthoritiesConstants.ADMIN + "')")
    public ResponseEntity<Void> deleteMecanico(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete Mecanico : {}", id);
        mecanicoService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
            .build();
    }
}
