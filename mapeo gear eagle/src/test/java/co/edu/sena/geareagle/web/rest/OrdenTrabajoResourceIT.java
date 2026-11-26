package co.edu.sena.geareagle.web.rest;

import static co.edu.sena.geareagle.domain.OrdenTrabajoAsserts.*;
import static co.edu.sena.geareagle.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import co.edu.sena.geareagle.IntegrationTest;
import co.edu.sena.geareagle.domain.Cliente;
import co.edu.sena.geareagle.domain.Moto;
import co.edu.sena.geareagle.domain.OrdenTrabajo;
import co.edu.sena.geareagle.domain.enumeration.EstadoOrden;
import co.edu.sena.geareagle.repository.OrdenTrabajoRepository;
import co.edu.sena.geareagle.service.OrdenTrabajoService;
import co.edu.sena.geareagle.service.dto.OrdenTrabajoDTO;
import co.edu.sena.geareagle.service.mapper.OrdenTrabajoMapper;
import jakarta.persistence.EntityManager;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link OrdenTrabajoResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class OrdenTrabajoResourceIT {

    private static final Instant DEFAULT_FECHA = Instant.ofEpochMilli(0L);
    private static final Instant UPDATED_FECHA = Instant.ofEpochMilli(1701957824223L);

    private static final EstadoOrden DEFAULT_ESTADO = EstadoOrden.PENDIENTE;
    private static final EstadoOrden UPDATED_ESTADO = EstadoOrden.EN_PROCESO;

    private static final String ENTITY_API_URL = "/api/orden-trabajos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private OrdenTrabajoRepository ordenTrabajoRepository;

    @Mock
    private OrdenTrabajoRepository ordenTrabajoRepositoryMock;

    @Autowired
    private OrdenTrabajoMapper ordenTrabajoMapper;

    @Mock
    private OrdenTrabajoService ordenTrabajoServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restOrdenTrabajoMockMvc;

    private OrdenTrabajo ordenTrabajo;

    private OrdenTrabajo insertedOrdenTrabajo;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static OrdenTrabajo createEntity(EntityManager em) {
        OrdenTrabajo ordenTrabajo = new OrdenTrabajo().fecha(DEFAULT_FECHA).estado(DEFAULT_ESTADO);
        // Add required entity
        Cliente cliente;
        if (TestUtil.findAll(em, Cliente.class).isEmpty()) {
            cliente = ClienteResourceIT.createEntity(em);
            em.persist(cliente);
            em.flush();
        } else {
            cliente = TestUtil.findAll(em, Cliente.class).getFirst();
        }
        ordenTrabajo.setCliente(cliente);
        // Add required entity
        Moto moto;
        if (TestUtil.findAll(em, Moto.class).isEmpty()) {
            moto = MotoResourceIT.createEntity();
            em.persist(moto);
            em.flush();
        } else {
            moto = TestUtil.findAll(em, Moto.class).getFirst();
        }
        ordenTrabajo.setMoto(moto);
        return ordenTrabajo;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static OrdenTrabajo createUpdatedEntity(EntityManager em) {
        OrdenTrabajo updatedOrdenTrabajo = new OrdenTrabajo().fecha(UPDATED_FECHA).estado(UPDATED_ESTADO);
        // Add required entity
        Cliente cliente;
        if (TestUtil.findAll(em, Cliente.class).isEmpty()) {
            cliente = ClienteResourceIT.createUpdatedEntity(em);
            em.persist(cliente);
            em.flush();
        } else {
            cliente = TestUtil.findAll(em, Cliente.class).getFirst();
        }
        updatedOrdenTrabajo.setCliente(cliente);
        // Add required entity
        Moto moto;
        if (TestUtil.findAll(em, Moto.class).isEmpty()) {
            moto = MotoResourceIT.createUpdatedEntity();
            em.persist(moto);
            em.flush();
        } else {
            moto = TestUtil.findAll(em, Moto.class).getFirst();
        }
        updatedOrdenTrabajo.setMoto(moto);
        return updatedOrdenTrabajo;
    }

    @BeforeEach
    void initTest() {
        ordenTrabajo = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedOrdenTrabajo != null) {
            ordenTrabajoRepository.delete(insertedOrdenTrabajo);
            insertedOrdenTrabajo = null;
        }
    }

    @Test
    @Transactional
    void createOrdenTrabajo() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the OrdenTrabajo
        OrdenTrabajoDTO ordenTrabajoDTO = ordenTrabajoMapper.toDto(ordenTrabajo);
        var returnedOrdenTrabajoDTO = om.readValue(
            restOrdenTrabajoMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ordenTrabajoDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            OrdenTrabajoDTO.class
        );

        // Validate the OrdenTrabajo in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedOrdenTrabajo = ordenTrabajoMapper.toEntity(returnedOrdenTrabajoDTO);
        assertOrdenTrabajoUpdatableFieldsEquals(returnedOrdenTrabajo, getPersistedOrdenTrabajo(returnedOrdenTrabajo));

        insertedOrdenTrabajo = returnedOrdenTrabajo;
    }

    @Test
    @Transactional
    void createOrdenTrabajoWithExistingId() throws Exception {
        // Create the OrdenTrabajo with an existing ID
        ordenTrabajo.setId(1L);
        OrdenTrabajoDTO ordenTrabajoDTO = ordenTrabajoMapper.toDto(ordenTrabajo);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restOrdenTrabajoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ordenTrabajoDTO)))
            .andExpect(status().isBadRequest());

        // Validate the OrdenTrabajo in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkFechaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        ordenTrabajo.setFecha(null);

        // Create the OrdenTrabajo, which fails.
        OrdenTrabajoDTO ordenTrabajoDTO = ordenTrabajoMapper.toDto(ordenTrabajo);

        restOrdenTrabajoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ordenTrabajoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkEstadoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        ordenTrabajo.setEstado(null);

        // Create the OrdenTrabajo, which fails.
        OrdenTrabajoDTO ordenTrabajoDTO = ordenTrabajoMapper.toDto(ordenTrabajo);

        restOrdenTrabajoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ordenTrabajoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllOrdenTrabajos() throws Exception {
        // Initialize the database
        insertedOrdenTrabajo = ordenTrabajoRepository.saveAndFlush(ordenTrabajo);

        // Get all the ordenTrabajoList
        restOrdenTrabajoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(ordenTrabajo.getId().intValue())))
            .andExpect(jsonPath("$.[*].fecha").value(hasItem(DEFAULT_FECHA.toString())))
            .andExpect(jsonPath("$.[*].estado").value(hasItem(DEFAULT_ESTADO.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllOrdenTrabajosWithEagerRelationshipsIsEnabled() throws Exception {
        when(ordenTrabajoServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restOrdenTrabajoMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(ordenTrabajoServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllOrdenTrabajosWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(ordenTrabajoServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restOrdenTrabajoMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(ordenTrabajoRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getOrdenTrabajo() throws Exception {
        // Initialize the database
        insertedOrdenTrabajo = ordenTrabajoRepository.saveAndFlush(ordenTrabajo);

        // Get the ordenTrabajo
        restOrdenTrabajoMockMvc
            .perform(get(ENTITY_API_URL_ID, ordenTrabajo.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(ordenTrabajo.getId().intValue()))
            .andExpect(jsonPath("$.fecha").value(DEFAULT_FECHA.toString()))
            .andExpect(jsonPath("$.estado").value(DEFAULT_ESTADO.toString()));
    }

    @Test
    @Transactional
    void getNonExistingOrdenTrabajo() throws Exception {
        // Get the ordenTrabajo
        restOrdenTrabajoMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingOrdenTrabajo() throws Exception {
        // Initialize the database
        insertedOrdenTrabajo = ordenTrabajoRepository.saveAndFlush(ordenTrabajo);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the ordenTrabajo
        OrdenTrabajo updatedOrdenTrabajo = ordenTrabajoRepository.findById(ordenTrabajo.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedOrdenTrabajo are not directly saved in db
        em.detach(updatedOrdenTrabajo);
        updatedOrdenTrabajo.fecha(UPDATED_FECHA).estado(UPDATED_ESTADO);
        OrdenTrabajoDTO ordenTrabajoDTO = ordenTrabajoMapper.toDto(updatedOrdenTrabajo);

        restOrdenTrabajoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, ordenTrabajoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(ordenTrabajoDTO))
            )
            .andExpect(status().isOk());

        // Validate the OrdenTrabajo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedOrdenTrabajoToMatchAllProperties(updatedOrdenTrabajo);
    }

    @Test
    @Transactional
    void putNonExistingOrdenTrabajo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ordenTrabajo.setId(longCount.incrementAndGet());

        // Create the OrdenTrabajo
        OrdenTrabajoDTO ordenTrabajoDTO = ordenTrabajoMapper.toDto(ordenTrabajo);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restOrdenTrabajoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, ordenTrabajoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(ordenTrabajoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OrdenTrabajo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchOrdenTrabajo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ordenTrabajo.setId(longCount.incrementAndGet());

        // Create the OrdenTrabajo
        OrdenTrabajoDTO ordenTrabajoDTO = ordenTrabajoMapper.toDto(ordenTrabajo);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOrdenTrabajoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(ordenTrabajoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OrdenTrabajo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamOrdenTrabajo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ordenTrabajo.setId(longCount.incrementAndGet());

        // Create the OrdenTrabajo
        OrdenTrabajoDTO ordenTrabajoDTO = ordenTrabajoMapper.toDto(ordenTrabajo);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOrdenTrabajoMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ordenTrabajoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the OrdenTrabajo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateOrdenTrabajoWithPatch() throws Exception {
        // Initialize the database
        insertedOrdenTrabajo = ordenTrabajoRepository.saveAndFlush(ordenTrabajo);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the ordenTrabajo using partial update
        OrdenTrabajo partialUpdatedOrdenTrabajo = new OrdenTrabajo();
        partialUpdatedOrdenTrabajo.setId(ordenTrabajo.getId());

        restOrdenTrabajoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedOrdenTrabajo.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedOrdenTrabajo))
            )
            .andExpect(status().isOk());

        // Validate the OrdenTrabajo in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertOrdenTrabajoUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedOrdenTrabajo, ordenTrabajo),
            getPersistedOrdenTrabajo(ordenTrabajo)
        );
    }

    @Test
    @Transactional
    void fullUpdateOrdenTrabajoWithPatch() throws Exception {
        // Initialize the database
        insertedOrdenTrabajo = ordenTrabajoRepository.saveAndFlush(ordenTrabajo);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the ordenTrabajo using partial update
        OrdenTrabajo partialUpdatedOrdenTrabajo = new OrdenTrabajo();
        partialUpdatedOrdenTrabajo.setId(ordenTrabajo.getId());

        partialUpdatedOrdenTrabajo.fecha(UPDATED_FECHA).estado(UPDATED_ESTADO);

        restOrdenTrabajoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedOrdenTrabajo.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedOrdenTrabajo))
            )
            .andExpect(status().isOk());

        // Validate the OrdenTrabajo in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertOrdenTrabajoUpdatableFieldsEquals(partialUpdatedOrdenTrabajo, getPersistedOrdenTrabajo(partialUpdatedOrdenTrabajo));
    }

    @Test
    @Transactional
    void patchNonExistingOrdenTrabajo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ordenTrabajo.setId(longCount.incrementAndGet());

        // Create the OrdenTrabajo
        OrdenTrabajoDTO ordenTrabajoDTO = ordenTrabajoMapper.toDto(ordenTrabajo);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restOrdenTrabajoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, ordenTrabajoDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(ordenTrabajoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OrdenTrabajo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchOrdenTrabajo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ordenTrabajo.setId(longCount.incrementAndGet());

        // Create the OrdenTrabajo
        OrdenTrabajoDTO ordenTrabajoDTO = ordenTrabajoMapper.toDto(ordenTrabajo);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOrdenTrabajoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(ordenTrabajoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OrdenTrabajo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamOrdenTrabajo() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ordenTrabajo.setId(longCount.incrementAndGet());

        // Create the OrdenTrabajo
        OrdenTrabajoDTO ordenTrabajoDTO = ordenTrabajoMapper.toDto(ordenTrabajo);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOrdenTrabajoMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(ordenTrabajoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the OrdenTrabajo in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteOrdenTrabajo() throws Exception {
        // Initialize the database
        insertedOrdenTrabajo = ordenTrabajoRepository.saveAndFlush(ordenTrabajo);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the ordenTrabajo
        restOrdenTrabajoMockMvc
            .perform(delete(ENTITY_API_URL_ID, ordenTrabajo.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return ordenTrabajoRepository.count();
    }

    protected void assertIncrementedRepositoryCount(long countBefore) {
        assertThat(countBefore + 1).isEqualTo(getRepositoryCount());
    }

    protected void assertDecrementedRepositoryCount(long countBefore) {
        assertThat(countBefore - 1).isEqualTo(getRepositoryCount());
    }

    protected void assertSameRepositoryCount(long countBefore) {
        assertThat(countBefore).isEqualTo(getRepositoryCount());
    }

    protected OrdenTrabajo getPersistedOrdenTrabajo(OrdenTrabajo ordenTrabajo) {
        return ordenTrabajoRepository.findById(ordenTrabajo.getId()).orElseThrow();
    }

    protected void assertPersistedOrdenTrabajoToMatchAllProperties(OrdenTrabajo expectedOrdenTrabajo) {
        assertOrdenTrabajoAllPropertiesEquals(expectedOrdenTrabajo, getPersistedOrdenTrabajo(expectedOrdenTrabajo));
    }

    protected void assertPersistedOrdenTrabajoToMatchUpdatableProperties(OrdenTrabajo expectedOrdenTrabajo) {
        assertOrdenTrabajoAllUpdatablePropertiesEquals(expectedOrdenTrabajo, getPersistedOrdenTrabajo(expectedOrdenTrabajo));
    }
}
