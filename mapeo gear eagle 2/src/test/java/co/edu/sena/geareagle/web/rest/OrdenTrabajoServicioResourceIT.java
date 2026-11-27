package co.edu.sena.geareagle.web.rest;

import static co.edu.sena.geareagle.domain.OrdenTrabajoServicioAsserts.*;
import static co.edu.sena.geareagle.web.rest.TestUtil.createUpdateProxyForBean;
import static co.edu.sena.geareagle.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import co.edu.sena.geareagle.IntegrationTest;
import co.edu.sena.geareagle.domain.OrdenTrabajo;
import co.edu.sena.geareagle.domain.OrdenTrabajoServicio;
import co.edu.sena.geareagle.domain.Servicio;
import co.edu.sena.geareagle.repository.OrdenTrabajoServicioRepository;
import co.edu.sena.geareagle.service.OrdenTrabajoServicioService;
import co.edu.sena.geareagle.service.dto.OrdenTrabajoServicioDTO;
import co.edu.sena.geareagle.service.mapper.OrdenTrabajoServicioMapper;
import jakarta.persistence.EntityManager;
import java.math.BigDecimal;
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
 * Integration tests for the {@link OrdenTrabajoServicioResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class OrdenTrabajoServicioResourceIT {

    private static final Integer DEFAULT_CANTIDAD = 1;
    private static final Integer UPDATED_CANTIDAD = 2;

    private static final BigDecimal DEFAULT_PRECIO_UNITARIO = new BigDecimal(1);
    private static final BigDecimal UPDATED_PRECIO_UNITARIO = new BigDecimal(2);

    private static final String ENTITY_API_URL = "/api/orden-trabajo-servicios";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private OrdenTrabajoServicioRepository ordenTrabajoServicioRepository;

    @Mock
    private OrdenTrabajoServicioRepository ordenTrabajoServicioRepositoryMock;

    @Autowired
    private OrdenTrabajoServicioMapper ordenTrabajoServicioMapper;

    @Mock
    private OrdenTrabajoServicioService ordenTrabajoServicioServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restOrdenTrabajoServicioMockMvc;

    private OrdenTrabajoServicio ordenTrabajoServicio;

    private OrdenTrabajoServicio insertedOrdenTrabajoServicio;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static OrdenTrabajoServicio createEntity(EntityManager em) {
        OrdenTrabajoServicio ordenTrabajoServicio = new OrdenTrabajoServicio()
            .cantidad(DEFAULT_CANTIDAD)
            .precioUnitario(DEFAULT_PRECIO_UNITARIO);
        // Add required entity
        OrdenTrabajo ordenTrabajo;
        if (TestUtil.findAll(em, OrdenTrabajo.class).isEmpty()) {
            ordenTrabajo = OrdenTrabajoResourceIT.createEntity(em);
            em.persist(ordenTrabajo);
            em.flush();
        } else {
            ordenTrabajo = TestUtil.findAll(em, OrdenTrabajo.class).getFirst();
        }
        ordenTrabajoServicio.setOrdenTrabajo(ordenTrabajo);
        // Add required entity
        Servicio servicio;
        if (TestUtil.findAll(em, Servicio.class).isEmpty()) {
            servicio = ServicioResourceIT.createEntity();
            em.persist(servicio);
            em.flush();
        } else {
            servicio = TestUtil.findAll(em, Servicio.class).getFirst();
        }
        ordenTrabajoServicio.setServicio(servicio);
        return ordenTrabajoServicio;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static OrdenTrabajoServicio createUpdatedEntity(EntityManager em) {
        OrdenTrabajoServicio updatedOrdenTrabajoServicio = new OrdenTrabajoServicio()
            .cantidad(UPDATED_CANTIDAD)
            .precioUnitario(UPDATED_PRECIO_UNITARIO);
        // Add required entity
        OrdenTrabajo ordenTrabajo;
        if (TestUtil.findAll(em, OrdenTrabajo.class).isEmpty()) {
            ordenTrabajo = OrdenTrabajoResourceIT.createUpdatedEntity(em);
            em.persist(ordenTrabajo);
            em.flush();
        } else {
            ordenTrabajo = TestUtil.findAll(em, OrdenTrabajo.class).getFirst();
        }
        updatedOrdenTrabajoServicio.setOrdenTrabajo(ordenTrabajo);
        // Add required entity
        Servicio servicio;
        if (TestUtil.findAll(em, Servicio.class).isEmpty()) {
            servicio = ServicioResourceIT.createUpdatedEntity();
            em.persist(servicio);
            em.flush();
        } else {
            servicio = TestUtil.findAll(em, Servicio.class).getFirst();
        }
        updatedOrdenTrabajoServicio.setServicio(servicio);
        return updatedOrdenTrabajoServicio;
    }

    @BeforeEach
    void initTest() {
        ordenTrabajoServicio = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedOrdenTrabajoServicio != null) {
            ordenTrabajoServicioRepository.delete(insertedOrdenTrabajoServicio);
            insertedOrdenTrabajoServicio = null;
        }
    }

    @Test
    @Transactional
    void createOrdenTrabajoServicio() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the OrdenTrabajoServicio
        OrdenTrabajoServicioDTO ordenTrabajoServicioDTO = ordenTrabajoServicioMapper.toDto(ordenTrabajoServicio);
        var returnedOrdenTrabajoServicioDTO = om.readValue(
            restOrdenTrabajoServicioMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ordenTrabajoServicioDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            OrdenTrabajoServicioDTO.class
        );

        // Validate the OrdenTrabajoServicio in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedOrdenTrabajoServicio = ordenTrabajoServicioMapper.toEntity(returnedOrdenTrabajoServicioDTO);
        assertOrdenTrabajoServicioUpdatableFieldsEquals(
            returnedOrdenTrabajoServicio,
            getPersistedOrdenTrabajoServicio(returnedOrdenTrabajoServicio)
        );

        insertedOrdenTrabajoServicio = returnedOrdenTrabajoServicio;
    }

    @Test
    @Transactional
    void createOrdenTrabajoServicioWithExistingId() throws Exception {
        // Create the OrdenTrabajoServicio with an existing ID
        ordenTrabajoServicio.setId(1L);
        OrdenTrabajoServicioDTO ordenTrabajoServicioDTO = ordenTrabajoServicioMapper.toDto(ordenTrabajoServicio);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restOrdenTrabajoServicioMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ordenTrabajoServicioDTO)))
            .andExpect(status().isBadRequest());

        // Validate the OrdenTrabajoServicio in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkCantidadIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        ordenTrabajoServicio.setCantidad(null);

        // Create the OrdenTrabajoServicio, which fails.
        OrdenTrabajoServicioDTO ordenTrabajoServicioDTO = ordenTrabajoServicioMapper.toDto(ordenTrabajoServicio);

        restOrdenTrabajoServicioMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ordenTrabajoServicioDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPrecioUnitarioIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        ordenTrabajoServicio.setPrecioUnitario(null);

        // Create the OrdenTrabajoServicio, which fails.
        OrdenTrabajoServicioDTO ordenTrabajoServicioDTO = ordenTrabajoServicioMapper.toDto(ordenTrabajoServicio);

        restOrdenTrabajoServicioMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ordenTrabajoServicioDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllOrdenTrabajoServicios() throws Exception {
        // Initialize the database
        insertedOrdenTrabajoServicio = ordenTrabajoServicioRepository.saveAndFlush(ordenTrabajoServicio);

        // Get all the ordenTrabajoServicioList
        restOrdenTrabajoServicioMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(ordenTrabajoServicio.getId().intValue())))
            .andExpect(jsonPath("$.[*].cantidad").value(hasItem(DEFAULT_CANTIDAD)))
            .andExpect(jsonPath("$.[*].precioUnitario").value(hasItem(sameNumber(DEFAULT_PRECIO_UNITARIO))));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllOrdenTrabajoServiciosWithEagerRelationshipsIsEnabled() throws Exception {
        when(ordenTrabajoServicioServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restOrdenTrabajoServicioMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(ordenTrabajoServicioServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllOrdenTrabajoServiciosWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(ordenTrabajoServicioServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restOrdenTrabajoServicioMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(ordenTrabajoServicioRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getOrdenTrabajoServicio() throws Exception {
        // Initialize the database
        insertedOrdenTrabajoServicio = ordenTrabajoServicioRepository.saveAndFlush(ordenTrabajoServicio);

        // Get the ordenTrabajoServicio
        restOrdenTrabajoServicioMockMvc
            .perform(get(ENTITY_API_URL_ID, ordenTrabajoServicio.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(ordenTrabajoServicio.getId().intValue()))
            .andExpect(jsonPath("$.cantidad").value(DEFAULT_CANTIDAD))
            .andExpect(jsonPath("$.precioUnitario").value(sameNumber(DEFAULT_PRECIO_UNITARIO)));
    }

    @Test
    @Transactional
    void getNonExistingOrdenTrabajoServicio() throws Exception {
        // Get the ordenTrabajoServicio
        restOrdenTrabajoServicioMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingOrdenTrabajoServicio() throws Exception {
        // Initialize the database
        insertedOrdenTrabajoServicio = ordenTrabajoServicioRepository.saveAndFlush(ordenTrabajoServicio);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the ordenTrabajoServicio
        OrdenTrabajoServicio updatedOrdenTrabajoServicio = ordenTrabajoServicioRepository
            .findById(ordenTrabajoServicio.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedOrdenTrabajoServicio are not directly saved in db
        em.detach(updatedOrdenTrabajoServicio);
        updatedOrdenTrabajoServicio.cantidad(UPDATED_CANTIDAD).precioUnitario(UPDATED_PRECIO_UNITARIO);
        OrdenTrabajoServicioDTO ordenTrabajoServicioDTO = ordenTrabajoServicioMapper.toDto(updatedOrdenTrabajoServicio);

        restOrdenTrabajoServicioMockMvc
            .perform(
                put(ENTITY_API_URL_ID, ordenTrabajoServicioDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(ordenTrabajoServicioDTO))
            )
            .andExpect(status().isOk());

        // Validate the OrdenTrabajoServicio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedOrdenTrabajoServicioToMatchAllProperties(updatedOrdenTrabajoServicio);
    }

    @Test
    @Transactional
    void putNonExistingOrdenTrabajoServicio() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ordenTrabajoServicio.setId(longCount.incrementAndGet());

        // Create the OrdenTrabajoServicio
        OrdenTrabajoServicioDTO ordenTrabajoServicioDTO = ordenTrabajoServicioMapper.toDto(ordenTrabajoServicio);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restOrdenTrabajoServicioMockMvc
            .perform(
                put(ENTITY_API_URL_ID, ordenTrabajoServicioDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(ordenTrabajoServicioDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OrdenTrabajoServicio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchOrdenTrabajoServicio() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ordenTrabajoServicio.setId(longCount.incrementAndGet());

        // Create the OrdenTrabajoServicio
        OrdenTrabajoServicioDTO ordenTrabajoServicioDTO = ordenTrabajoServicioMapper.toDto(ordenTrabajoServicio);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOrdenTrabajoServicioMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(ordenTrabajoServicioDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OrdenTrabajoServicio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamOrdenTrabajoServicio() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ordenTrabajoServicio.setId(longCount.incrementAndGet());

        // Create the OrdenTrabajoServicio
        OrdenTrabajoServicioDTO ordenTrabajoServicioDTO = ordenTrabajoServicioMapper.toDto(ordenTrabajoServicio);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOrdenTrabajoServicioMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ordenTrabajoServicioDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the OrdenTrabajoServicio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateOrdenTrabajoServicioWithPatch() throws Exception {
        // Initialize the database
        insertedOrdenTrabajoServicio = ordenTrabajoServicioRepository.saveAndFlush(ordenTrabajoServicio);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the ordenTrabajoServicio using partial update
        OrdenTrabajoServicio partialUpdatedOrdenTrabajoServicio = new OrdenTrabajoServicio();
        partialUpdatedOrdenTrabajoServicio.setId(ordenTrabajoServicio.getId());

        partialUpdatedOrdenTrabajoServicio.cantidad(UPDATED_CANTIDAD).precioUnitario(UPDATED_PRECIO_UNITARIO);

        restOrdenTrabajoServicioMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedOrdenTrabajoServicio.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedOrdenTrabajoServicio))
            )
            .andExpect(status().isOk());

        // Validate the OrdenTrabajoServicio in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertOrdenTrabajoServicioUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedOrdenTrabajoServicio, ordenTrabajoServicio),
            getPersistedOrdenTrabajoServicio(ordenTrabajoServicio)
        );
    }

    @Test
    @Transactional
    void fullUpdateOrdenTrabajoServicioWithPatch() throws Exception {
        // Initialize the database
        insertedOrdenTrabajoServicio = ordenTrabajoServicioRepository.saveAndFlush(ordenTrabajoServicio);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the ordenTrabajoServicio using partial update
        OrdenTrabajoServicio partialUpdatedOrdenTrabajoServicio = new OrdenTrabajoServicio();
        partialUpdatedOrdenTrabajoServicio.setId(ordenTrabajoServicio.getId());

        partialUpdatedOrdenTrabajoServicio.cantidad(UPDATED_CANTIDAD).precioUnitario(UPDATED_PRECIO_UNITARIO);

        restOrdenTrabajoServicioMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedOrdenTrabajoServicio.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedOrdenTrabajoServicio))
            )
            .andExpect(status().isOk());

        // Validate the OrdenTrabajoServicio in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertOrdenTrabajoServicioUpdatableFieldsEquals(
            partialUpdatedOrdenTrabajoServicio,
            getPersistedOrdenTrabajoServicio(partialUpdatedOrdenTrabajoServicio)
        );
    }

    @Test
    @Transactional
    void patchNonExistingOrdenTrabajoServicio() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ordenTrabajoServicio.setId(longCount.incrementAndGet());

        // Create the OrdenTrabajoServicio
        OrdenTrabajoServicioDTO ordenTrabajoServicioDTO = ordenTrabajoServicioMapper.toDto(ordenTrabajoServicio);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restOrdenTrabajoServicioMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, ordenTrabajoServicioDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(ordenTrabajoServicioDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OrdenTrabajoServicio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchOrdenTrabajoServicio() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ordenTrabajoServicio.setId(longCount.incrementAndGet());

        // Create the OrdenTrabajoServicio
        OrdenTrabajoServicioDTO ordenTrabajoServicioDTO = ordenTrabajoServicioMapper.toDto(ordenTrabajoServicio);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOrdenTrabajoServicioMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(ordenTrabajoServicioDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OrdenTrabajoServicio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamOrdenTrabajoServicio() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ordenTrabajoServicio.setId(longCount.incrementAndGet());

        // Create the OrdenTrabajoServicio
        OrdenTrabajoServicioDTO ordenTrabajoServicioDTO = ordenTrabajoServicioMapper.toDto(ordenTrabajoServicio);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOrdenTrabajoServicioMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(ordenTrabajoServicioDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the OrdenTrabajoServicio in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteOrdenTrabajoServicio() throws Exception {
        // Initialize the database
        insertedOrdenTrabajoServicio = ordenTrabajoServicioRepository.saveAndFlush(ordenTrabajoServicio);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the ordenTrabajoServicio
        restOrdenTrabajoServicioMockMvc
            .perform(delete(ENTITY_API_URL_ID, ordenTrabajoServicio.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return ordenTrabajoServicioRepository.count();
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

    protected OrdenTrabajoServicio getPersistedOrdenTrabajoServicio(OrdenTrabajoServicio ordenTrabajoServicio) {
        return ordenTrabajoServicioRepository.findById(ordenTrabajoServicio.getId()).orElseThrow();
    }

    protected void assertPersistedOrdenTrabajoServicioToMatchAllProperties(OrdenTrabajoServicio expectedOrdenTrabajoServicio) {
        assertOrdenTrabajoServicioAllPropertiesEquals(
            expectedOrdenTrabajoServicio,
            getPersistedOrdenTrabajoServicio(expectedOrdenTrabajoServicio)
        );
    }

    protected void assertPersistedOrdenTrabajoServicioToMatchUpdatableProperties(OrdenTrabajoServicio expectedOrdenTrabajoServicio) {
        assertOrdenTrabajoServicioAllUpdatablePropertiesEquals(
            expectedOrdenTrabajoServicio,
            getPersistedOrdenTrabajoServicio(expectedOrdenTrabajoServicio)
        );
    }
}
