package co.edu.sena.geareagle.web.rest;

import co.edu.sena.geareagle.repository.ClienteMotoRepository;
import co.edu.sena.geareagle.security.AuthoritiesConstants;
import co.edu.sena.geareagle.service.ClienteMotoService;
import co.edu.sena.geareagle.service.dto.ClienteMotoDTO;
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
 * REST controller for managing {@link co.edu.sena.geareagle.domain.ClienteMoto}.
 */
@RestController
@RequestMapping("/api/cliente-motos")
public class ClienteMotoResource {

    private static final Logger LOG = LoggerFactory.getLogger(ClienteMotoResource.class);

    private static final String ENTITY_NAME = "clienteMoto";

    @Value("${jhipster.clientApp.name:geareagle}")
    private String applicationName;

    private final ClienteMotoService clienteMotoService;

    private final ClienteMotoRepository clienteMotoRepository;

    public ClienteMotoResource(ClienteMotoService clienteMotoService, ClienteMotoRepository clienteMotoRepository) {
        this.clienteMotoService = clienteMotoService;
        this.clienteMotoRepository = clienteMotoRepository;
    }

    /**
     * {@code POST  /cliente-motos} : Create a new clienteMoto.
     *
     * @param clienteMotoDTO the clienteMotoDTO to create.
     * @return the {@link ResponseEntity} with status {@code 201 (Created)} and with body the new clienteMotoDTO, or with status {@code 400 (Bad Request)} if the clienteMoto already has an ID.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PostMapping("")
    @PreAuthorize("hasAnyAuthority('" + AuthoritiesConstants.ADMIN + "', '" + AuthoritiesConstants.ALMACENISTA + "')")
    public ResponseEntity<ClienteMotoDTO> createClienteMoto(@Valid @RequestBody ClienteMotoDTO clienteMotoDTO) throws URISyntaxException {
        LOG.debug("REST request to save ClienteMoto : {}", clienteMotoDTO);
        if (clienteMotoDTO.getId() != null) {
            throw new BadRequestAlertException("A new clienteMoto cannot already have an ID", ENTITY_NAME, "idexists");
        }
        clienteMotoDTO = clienteMotoService.save(clienteMotoDTO);
        return ResponseEntity.created(new URI("/api/cliente-motos/" + clienteMotoDTO.getId()))
            .headers(HeaderUtil.createEntityCreationAlert(applicationName, false, ENTITY_NAME, clienteMotoDTO.getId().toString()))
            .body(clienteMotoDTO);
    }

    /**
     * {@code PUT  /cliente-motos/:id} : Updates an existing clienteMoto.
     *
     * @param id the id of the clienteMotoDTO to save.
     * @param clienteMotoDTO the clienteMotoDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated clienteMotoDTO,
     * or with status {@code 400 (Bad Request)} if the clienteMotoDTO is not valid,
     * or with status {@code 500 (Internal Server Error)} if the clienteMotoDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PutMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('" + AuthoritiesConstants.ADMIN + "', '" + AuthoritiesConstants.ALMACENISTA + "')")
    public ResponseEntity<ClienteMotoDTO> updateClienteMoto(
        @PathVariable(value = "id", required = false) final Long id,
        @Valid @RequestBody ClienteMotoDTO clienteMotoDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to update ClienteMoto : {}, {}", id, clienteMotoDTO);
        if (clienteMotoDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, clienteMotoDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!clienteMotoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        clienteMotoDTO = clienteMotoService.update(clienteMotoDTO);
        return ResponseEntity.ok()
            .headers(HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, clienteMotoDTO.getId().toString()))
            .body(clienteMotoDTO);
    }

    /**
     * {@code PATCH  /cliente-motos/:id} : Partial updates given fields of an existing clienteMoto, field will ignore if it is null
     *
     * @param id the id of the clienteMotoDTO to save.
     * @param clienteMotoDTO the clienteMotoDTO to update.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the updated clienteMotoDTO,
     * or with status {@code 400 (Bad Request)} if the clienteMotoDTO is not valid,
     * or with status {@code 404 (Not Found)} if the clienteMotoDTO is not found,
     * or with status {@code 500 (Internal Server Error)} if the clienteMotoDTO couldn't be updated.
     * @throws URISyntaxException if the Location URI syntax is incorrect.
     */
    @PatchMapping(value = "/{id}", consumes = { "application/json", "application/merge-patch+json" })
    @PreAuthorize("hasAnyAuthority('" + AuthoritiesConstants.ADMIN + "', '" + AuthoritiesConstants.ALMACENISTA + "')")
    public ResponseEntity<ClienteMotoDTO> partialUpdateClienteMoto(
        @PathVariable(value = "id", required = false) final Long id,
        @NotNull @RequestBody ClienteMotoDTO clienteMotoDTO
    ) throws URISyntaxException {
        LOG.debug("REST request to partially update ClienteMoto : {}, {}", id, clienteMotoDTO);
        if (clienteMotoDTO.getId() == null) {
            throw new BadRequestAlertException("Invalid id", ENTITY_NAME, "idnull");
        }
        if (!Objects.equals(id, clienteMotoDTO.getId())) {
            throw new BadRequestAlertException("Invalid ID", ENTITY_NAME, "idinvalid");
        }

        if (!clienteMotoRepository.existsById(id)) {
            throw new BadRequestAlertException("Entity not found", ENTITY_NAME, "idnotfound");
        }

        Optional<ClienteMotoDTO> result = clienteMotoService.partialUpdate(clienteMotoDTO);

        return ResponseUtil.wrapOrNotFound(
            result,
            HeaderUtil.createEntityUpdateAlert(applicationName, false, ENTITY_NAME, clienteMotoDTO.getId().toString())
        );
    }

    /**
     * {@code GET  /cliente-motos} : get all the Cliente Motos.
     *
     * @param pageable the pagination information.
     * @param eagerload flag to eager load entities from relationships (This is applicable for many-to-many).
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and the list of Cliente Motos in body.
     */
    @GetMapping("")
    @PreAuthorize("hasAnyAuthority('" + AuthoritiesConstants.ADMIN + "', '" + AuthoritiesConstants.ALMACENISTA + "', '" + AuthoritiesConstants.MECANICO + "')")
    public ResponseEntity<List<ClienteMotoDTO>> getAllClienteMotos(
        @org.springdoc.core.annotations.ParameterObject Pageable pageable,
        @RequestParam(name = "eagerload", required = false, defaultValue = "true") boolean eagerload
    ) {
        LOG.debug("REST request to get a page of ClienteMotos");
        Page<ClienteMotoDTO> page;
        if (eagerload) {
            page = clienteMotoService.findAllWithEagerRelationships(pageable);
        } else {
            page = clienteMotoService.findAll(pageable);
        }
        HttpHeaders headers = PaginationUtil.generatePaginationHttpHeaders(ServletUriComponentsBuilder.fromCurrentRequest(), page);
        return ResponseEntity.ok().headers(headers).body(page.getContent());
    }

    /**
     * {@code GET  /cliente-motos/:id} : get the "id" clienteMoto.
     *
     * @param id the id of the clienteMotoDTO to retrieve.
     * @return the {@link ResponseEntity} with status {@code 200 (OK)} and with body the clienteMotoDTO, or with status {@code 404 (Not Found)}.
     */
    @GetMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('" + AuthoritiesConstants.ADMIN + "', '" + AuthoritiesConstants.ALMACENISTA + "', '" + AuthoritiesConstants.MECANICO + "')")
    public ResponseEntity<ClienteMotoDTO> getClienteMoto(@PathVariable("id") Long id) {
        LOG.debug("REST request to get ClienteMoto : {}", id);
        Optional<ClienteMotoDTO> clienteMotoDTO = clienteMotoService.findOne(id);
        return ResponseUtil.wrapOrNotFound(clienteMotoDTO);
    }

    /**
     * {@code DELETE  /cliente-motos/:id} : delete the "id" clienteMoto.
     *
     * @param id the id of the clienteMotoDTO to delete.
     * @return the {@link ResponseEntity} with status {@code 204 (NO_CONTENT)}.
     */
    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyAuthority('" + AuthoritiesConstants.ADMIN + "')")
    public ResponseEntity<Void> deleteClienteMoto(@PathVariable("id") Long id) {
        LOG.debug("REST request to delete ClienteMoto : {}", id);
        clienteMotoService.delete(id);
        return ResponseEntity.noContent()
            .headers(HeaderUtil.createEntityDeletionAlert(applicationName, false, ENTITY_NAME, id.toString()))
            .build();
    }
}
