package co.edu.sena.geareagle.web.rest;

import co.edu.sena.geareagle.repository.OrdenTrabajoProductoRepository;
import co.edu.sena.geareagle.security.AuthoritiesConstants;
import co.edu.sena.geareagle.service.OrdenTrabajoProductoService;
import co.edu.sena.geareagle.service.dto.OrdenTrabajoProductoDTO;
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
 * REST controller for managing {@link co.edu.sena.geareagle.domain.OrdenTrabajoProducto}.
 */
@RestController
@RequestMapping("/api/orden-trabajo-productos")
public class OrdenTrabajoProductoResource {

    private static final Logger LOG = LoggerFactory.getLogger(OrdenTrabajoProductoResource.class);

    private static final String ENTITY_NAME = "ordenTrabajoProducto";

    @Value("${jhipster.clientApp.name:geareagle}")
    private String applicationName;

    private final OrdenTrabajoProductoService ordenTrabajoProductoService;

    private final OrdenTrabajoProductoRepository ordenTrabajoProductoRepository;

    public OrdenTrabajoProductoResource(
        OrdenTrabajoProductoService ordenTrabajoProductoService,
        OrdenTrabajoProductoRepository ordenTrabajoProductoRepository
    ) {
        this.ordenTrabajoProductoService = ordenTrabajoProductoService;
        this.ordenTrabajoProductoRepository = ordenTrabajoProductoRepository;
    }

    /**
     * {@code POST  /orden-trabajo-productos} : Create a new ordenTrabajoProducto.
     *
     * @param ordenTrabajoProductoDTO the ordenTrabajoProductoDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new ordenTrabajoProductoDTO, or with status {@code 400 (Bad Request)} if the ordenTrabajoProducto already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    @PreAuthorize("hasAnyAuthority('" + AuthoritiesConstants.ADMIN + "', '" + AuthoritiesConstants.MECANICO + "')")
    public ResponseEntity<OrdenTrabajoProductoDTO> createOrdenTrabajoProducto(
        @Valid @RequestBody OrdenTrabajoProductoDTO ordenTrabajoProductoDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to save OrdenTrabajoProducto : {}", ordenTrabajoProductoDTO);
        if (ordenTrabajoProductoDTO.getId() != null) {
            throw new BadRequestAlertException("A new ordenTrabajoProducto cannot already have an ID", ENTITY_NAME, "idexists");
        }
        ordenTrabajoProductoDTO = ordenTrabajoProductoService.save(ordenTrabajoProductoDTO);
        return ResponseEntity.created(new URI("/api/orden-trabajo-productos/" + ordenTrabajoProductoDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, ordenTrabajoProductoDTO.getId().toString()))
            .body(ordenTrabajoProductoDTO);
    }

    /**
     * {@code PUT  /orden-trabajo-productos/:id} : Updates an existing ordenTrabajoProducto.
     *
     * @param id the id of the ordenTrabajoProductoDTO to save.
     * @param ordenTrabajoProductoDTO the ordenTrabajoProductoDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated ordenTrabajoProductoDTO,
     * or with status {@code 400 (Bad Request)} if the ordenTrabajoProductoDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the ordenTrabajoProductoDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('" + AuthoritiesConstants.ADMIN + "', '" + AuthoritiesConstants.MECANICO + "')")
    public ResponseEntity<OrdenTrabajoProductoDTO> updateOrdenTrabajoProducto(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody OrdenTrabajoProductoDTO ordenTrabajoProductoDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update OrdenTrabajoProducto : {}, {}", id, ordenTrabajoProductoDTO);
        if (ordenTrabajoProductoDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, ordenTrabajoProductoDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!ordenTrabajoProductoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        ordenTrabajoProductoDTO = ordenTrabajoProductoService.update(ordenTrabajoProductoDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, ordenTrabajoProductoDTO.getId().toString()))
            .body(ordenTrabajoProductoDTO);
    }

    /**
     * {@code PATCH  /orden-trabajo-productos/:id} : Partial updates given fields of an existing ordenTrabajoProducto, field will ignore if it is null
     *
     * @param id the id of the ordenTrabajoProductoDTO to save.
     * @param ordenTrabajoProductoDTO the ordenTrabajoProductoDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated ordenTrabajoProductoDTO,
     * or with status {@code 400 (Bad Request)} if the ordenTrabajoProductoDTO is not valid,
     * or with status {@code 404 (Not Found)} if the ordenTrabajoProductoDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the ordenTrabajoProductoDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    @PreAuthorize("hasAnyAuthority('" + AuthoritiesConstants.ADMIN + "', '" + AuthoritiesConstants.MECANICO + "')")
    public ResponseEntity<OrdenTrabajoProductoDTO> partialUpdateOrdenTrabajoProducto(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody OrdenTrabajoProductoDTO ordenTrabajoProductoDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update OrdenTrabajoProducto : {}, {}", id, ordenTrabajoProductoDTO);
        if (ordenTrabajoProductoDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, ordenTrabajoProductoDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!ordenTrabajoProductoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<OrdenTrabajoProductoDTO> result = ordenTrabajoProductoService.partialUpdate(ordenTrabajoProductoDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, ordenTrabajoProductoDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /orden-trabajo-productos} : get all the Orden Trabajo Productos.
     *
     * @param pageable the pagination information.
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Orden Trabajo Productos in body.
     */
    @GetMapping("")
    @PreAuthorize("hasAnyAuthority('" + AuthoritiesConstants.ADMIN + "', '" + AuthoritiesConstants.ALMACENISTA + "', '" + AuthoritiesConstants.MECANICO + "')")
    public ResponseEntity<List<OrdenTrabajoProductoDTO>> getAllOrdenTrabajoProductos(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get a page of OrdenTrabajoProductos");
        Page<OrdenTrabajoProductoDTO> page;
        if (eagerload) {
            page = ordenTrabajoProductoService.findAllWithEagerRelationships(pageable);
        } else {
            page = ordenTrabajoProductoService.findAll(pageable);
        }
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /orden-trabajo-productos/:id} : get the "id" ordenTrabajoProducto.
     *
     * @param id the id of the ordenTrabajoProductoDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the ordenTrabajoProductoDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('" + AuthoritiesConstants.ADMIN + "', '" + AuthoritiesConstants.ALMACENISTA + "', '" + AuthoritiesConstants.MECANICO + "')")
    public ResponseEntity<OrdenTrabajoProductoDTO> getOrdenTrabajoProducto(@PathVariable("id") Long id) {
        LOG.debug("REST request to get OrdenTrabajoProducto : {}", id);
        Optional<OrdenTrabajoProductoDTO> ordenTrabajoProductoDTO = ordenTrabajoProductoService.findOne(id);
        return ResponseUtil.wrapOrNotFound(ordenTrabajoProductoDTO);
    }

    /**
     * {@code DELETE  /orden-trabajo-productos/:id} : delete the "id" ordenTrabajoProducto.
     *
     * @param id the id of the ordenTrabajoProductoDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('" + AuthoritiesConstants.ADMIN + "')")
    public ResponseEntity<Void> deleteOrdenTrabajoProducto(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete OrdenTrabajoProducto : {}", id);
        ordenTrabajoProductoService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
            .build();
    }
}
