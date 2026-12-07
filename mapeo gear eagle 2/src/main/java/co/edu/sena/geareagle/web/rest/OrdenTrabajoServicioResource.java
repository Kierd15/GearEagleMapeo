package co.edu.sena.geareagle.web.rest;

import co.edu.sena.geareagle.repository.OrdenTrabajoServicioRepository;
import co.edu.sena.geareagle.security.AuthoritiesConstants;
import co.edu.sena.geareagle.service.OrdenTrabajoServicioService;
import co.edu.sena.geareagle.service.dto.OrdenTrabajoServicioDTO;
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
 * REST controller for managing {@link co.edu.sena.geareagle.domain.OrdenTrabajoServicio}.
 */
@RestController
@RequestMapping("/api/orden-trabajo-servicios")
public class OrdenTrabajoServicioResource {

    private static final Logger LOG = LoggerFactory.getLogger(OrdenTrabajoServicioResource.class);

    private static final String ENTITY_NAME = "ordenTrabajoServicio";

    @Value("${jhipster.clientApp.name:geareagle}")
    private String applicationName;

    private final OrdenTrabajoServicioService ordenTrabajoServicioService;

    private final OrdenTrabajoServicioRepository ordenTrabajoServicioRepository;

    public OrdenTrabajoServicioResource(
        OrdenTrabajoServicioService ordenTrabajoServicioService,
        OrdenTrabajoServicioRepository ordenTrabajoServicioRepository
    ) {
        this.ordenTrabajoServicioService = ordenTrabajoServicioService;
        this.ordenTrabajoServicioRepository = ordenTrabajoServicioRepository;
    }

    /**
     * {@code POST  /orden-trabajo-servicios} : Create a new ordenTrabajoServicio.
     *
     * @param ordenTrabajoServicioDTO the ordenTrabajoServicioDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new ordenTrabajoServicioDTO, or with status {@code 400 (Bad Request)} if the ordenTrabajoServicio already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    @PreAuthorize("hasAnyAuthority('" + AuthoritiesConstants.ADMIN + "', '" + AuthoritiesConstants.MECANICO + "')")
    public ResponseEntity<OrdenTrabajoServicioDTO> createOrdenTrabajoServicio(
        @Valid @RequestBody OrdenTrabajoServicioDTO ordenTrabajoServicioDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save OrdenTrabajoServicio : {}", ordenTrabajoServicioDTO);
        if (ordenTrabajoServicioDTO.getId() != null) {
            throw new BadRequestAlertException("A new ordenTrabajoServicio cannot already have an ID", ENTITY_NAME, "idexists");
        }
        ordenTrabajoServicioDTO = ordenTrabajoServicioService.save(ordenTrabajoServicioDTO);
        return ResponseEntity.created(new URI("/api/orden-trabajo-servicios/" + ordenTrabajoServicioDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, ordenTrabajoServicioDTO.getId().toString()))
            .body(ordenTrabajoServicioDTO);
    }

    /**
     * {@code PUT  /orden-trabajo-servicios/:id} : Updates an existing ordenTrabajoServicio.
     *
     * @param id the id of the ordenTrabajoServicioDTO to save.
     * @param ordenTrabajoServicioDTO the ordenTrabajoServicioDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated ordenTrabajoServicioDTO,
     * or with status {@code 400 (Bad Request)} if the ordenTrabajoServicioDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the ordenTrabajoServicioDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('" + AuthoritiesConstants.ADMIN + "', '" + AuthoritiesConstants.MECANICO + "')")
    public ResponseEntity<OrdenTrabajoServicioDTO> updateOrdenTrabajoServicio(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody OrdenTrabajoServicioDTO ordenTrabajoServicioDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update OrdenTrabajoServicio : {}, {}", id, ordenTrabajoServicioDTO);
        if (ordenTrabajoServicioDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, ordenTrabajoServicioDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!ordenTrabajoServicioRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        ordenTrabajoServicioDTO = ordenTrabajoServicioService.update(ordenTrabajoServicioDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, ordenTrabajoServicioDTO.getId().toString()))
            .body(ordenTrabajoServicioDTO);
    }

    /**
     * {@code PATCH  /orden-trabajo-servicios/:id} : Partial updates given fields of an existing ordenTrabajoServicio, field will ignore if it is null
     *
     * @param id the id of the ordenTrabajoServicioDTO to save.
     * @param ordenTrabajoServicioDTO the ordenTrabajoServicioDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated ordenTrabajoServicioDTO,
     * or with status {@code 400 (Bad Request)} if the ordenTrabajoServicioDTO is not valid,
     * or with status {@code 404 (Not Found)} if the ordenTrabajoServicioDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the ordenTrabajoServicioDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    @PreAuthorize("hasAnyAuthority('" + AuthoritiesConstants.ADMIN + "', '" + AuthoritiesConstants.MECANICO + "')")
    public ResponseEntity<OrdenTrabajoServicioDTO> partialUpdateOrdenTrabajoServicio(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody OrdenTrabajoServicioDTO ordenTrabajoServicioDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update OrdenTrabajoServicio : {}, {}", id, ordenTrabajoServicioDTO);
        if (ordenTrabajoServicioDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, ordenTrabajoServicioDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!ordenTrabajoServicioRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<OrdenTrabajoServicioDTO> result = ordenTrabajoServicioService.partialUpdate(ordenTrabajoServicioDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, ordenTrabajoServicioDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /orden-trabajo-servicios} : get all the Orden Trabajo Servicios.
     *
     * @param pageable the pagination information.
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Orden Trabajo Servicios in body.
     */
    @GetMapping("")
    @PreAuthorize("hasAnyAuthority('" + AuthoritiesConstants.ADMIN + "', '" + AuthoritiesConstants.ALMACENISTA + "', '" + AuthoritiesConstants.MECANICO + "')")
    public ResponseEntity<List<OrdenTrabajoServicioDTO>> getAllOrdenTrabajoServicios(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get a page of OrdenTrabajoServicios");
        Page<OrdenTrabajoServicioDTO> page;
        if (eagerload) {
            page = ordenTrabajoServicioService.findAllWithEagerRelationships(pageable);
        } else {
            page = ordenTrabajoServicioService.findAll(pageable);
        }
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /orden-trabajo-servicios/:id} : get the "id" ordenTrabajoServicio.
     *
     * @param id the id of the ordenTrabajoServicioDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the ordenTrabajoServicioDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('" + AuthoritiesConstants.ADMIN + "', '" + AuthoritiesConstants.ALMACENISTA + "', '" + AuthoritiesConstants.MECANICO + "')")
    public ResponseEntity<OrdenTrabajoServicioDTO> getOrdenTrabajoServicio(@PathVariable("id") Long id) {
        LOG.debug("REST request to get OrdenTrabajoServicio : {}", id);
        Optional<OrdenTrabajoServicioDTO> ordenTrabajoServicioDTO = ordenTrabajoServicioService.findOne(id);
        return ResponseUtil.wrapOrNotFound(ordenTrabajoServicioDTO);
    }

    /**
     * {@code DELETE  /orden-trabajo-servicios/:id} : delete the "id" ordenTrabajoServicio.
     *
     * @param id the id of the ordenTrabajoServicioDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('" + AuthoritiesConstants.ADMIN + "')")
    public ResponseEntity<Void> deleteOrdenTrabajoServicio(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete OrdenTrabajoServicio : {}", id);
        ordenTrabajoServicioService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
            .build();
    }
}
