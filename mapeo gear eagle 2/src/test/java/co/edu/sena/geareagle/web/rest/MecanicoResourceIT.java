package co.edu.sena.geareagle.web.rest;

import static co.edu.sena.geareagle.domain.MecanicoAsserts.*;
import static co.edu.sena.geareagle.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import co.edu.sena.geareagle.IntegrationTest;
import co.edu.sena.geareagle.domain.Cuenta;
import co.edu.sena.geareagle.domain.Mecanico;
import co.edu.sena.geareagle.domain.enumeration.Estado;
import co.edu.sena.geareagle.repository.MecanicoRepository;
import co.edu.sena.geareagle.service.MecanicoService;
import co.edu.sena.geareagle.service.dto.MecanicoDTO;
import co.edu.sena.geareagle.service.mapper.MecanicoMapper;
import jakarta.persistence.EntityManager;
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
 * Integration tests for the {@link MecanicoResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class MecanicoResourceIT {

    private static final Estado DEFAULT_ESTADO = Estado.ACTIVO;
    private static final Estado UPDATED_ESTADO = Estado.INACTIVO;

    private static final String ENTITY_API_URL = "/api/mecanicos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MecanicoRepository mecanicoRepository;

    @Mock
    private MecanicoRepository mecanicoRepositoryMock;

    @Autowired
    private MecanicoMapper mecanicoMapper;

    @Mock
    private MecanicoService mecanicoServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMecanicoMockMvc;

    private Mecanico mecanico;

    private Mecanico insertedMecanico;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Mecanico createEntity(EntityManager em) {
        Mecanico mecanico = new Mecanico().estado(DEFAULT_ESTADO);
        // Add required entity
        Cuenta cuenta;
        if (TestUtil.findAll(em, Cuenta.class).isEmpty()) {
            cuenta = CuentaResourceIT.createEntity(em);
            em.persist(cuenta);
            em.flush();
        } else {
            cuenta = TestUtil.findAll(em, Cuenta.class).getFirst();
        }
        mecanico.setCuenta(cuenta);
        return mecanico;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Mecanico createUpdatedEntity(EntityManager em) {
        Mecanico updatedMecanico = new Mecanico().estado(UPDATED_ESTADO);
        // Add required entity
        Cuenta cuenta;
        if (TestUtil.findAll(em, Cuenta.class).isEmpty()) {
            cuenta = CuentaResourceIT.createUpdatedEntity(em);
            em.persist(cuenta);
            em.flush();
        } else {
            cuenta = TestUtil.findAll(em, Cuenta.class).getFirst();
        }
        updatedMecanico.setCuenta(cuenta);
        return updatedMecanico;
    }

    @BeforeEach
    void initTest() {
        mecanico = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedMecanico != null) {
            mecanicoRepository.delete(insertedMecanico);
            insertedMecanico = null;
        }
    }

    @Test
    @Transactional
    void createMecanico() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Mecanico
        MecanicoDTO mecanicoDTO = mecanicoMapper.toDto(mecanico);
        var returnedMecanicoDTO = om.readValue(
            restMecanicoMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mecanicoDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MecanicoDTO.class
        );

        // Validate the Mecanico in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedMecanico = mecanicoMapper.toEntity(returnedMecanicoDTO);
        assertMecanicoUpdatableFieldsEquals(returnedMecanico, getPersistedMecanico(returnedMecanico));

        insertedMecanico = returnedMecanico;
    }

    @Test
    @Transactional
    void createMecanicoWithExistingId() throws Exception {
        // Create the Mecanico with an existing ID
        mecanico.setId(1L);
        MecanicoDTO mecanicoDTO = mecanicoMapper.toDto(mecanico);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMecanicoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mecanicoDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Mecanico in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkEstadoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        mecanico.setEstado(null);

        // Create the Mecanico, which fails.
        MecanicoDTO mecanicoDTO = mecanicoMapper.toDto(mecanico);

        restMecanicoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mecanicoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllMecanicos() throws Exception {
        // Initialize the database
        insertedMecanico = mecanicoRepository.saveAndFlush(mecanico);

        // Get all the mecanicoList
        restMecanicoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(mecanico.getId().intValue())))
            .andExpect(jsonPath("$.[*].estado").value(hasItem(DEFAULT_ESTADO.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllMecanicosWithEagerRelationshipsIsEnabled() throws Exception {
        when(mecanicoServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restMecanicoMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(mecanicoServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllMecanicosWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(mecanicoServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restMecanicoMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(mecanicoRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getMecanico() throws Exception {
        // Initialize the database
        insertedMecanico = mecanicoRepository.saveAndFlush(mecanico);

        // Get the mecanico
        restMecanicoMockMvc
            .perform(get(ENTITY_API_URL_ID, mecanico.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(mecanico.getId().intValue()))
            .andExpect(jsonPath("$.estado").value(DEFAULT_ESTADO.toString()));
    }

    @Test
    @Transactional
    void getNonExistingMecanico() throws Exception {
        // Get the mecanico
        restMecanicoMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMecanico() throws Exception {
        // Initialize the database
        insertedMecanico = mecanicoRepository.saveAndFlush(mecanico);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the mecanico
        Mecanico updatedMecanico = mecanicoRepository.findById(mecanico.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedMecanico are not directly saved in db
        em.detach(updatedMecanico);
        updatedMecanico.estado(UPDATED_ESTADO);
        MecanicoDTO mecanicoDTO = mecanicoMapper.toDto(updatedMecanico);

        restMecanicoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, mecanicoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(mecanicoDTO))
            )
            .andExpect(status().isOk());

        // Validate the Mecanico in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMecanicoToMatchAllProperties(updatedMecanico);
    }

    @Test
    @Transactional
    void putNonExistingMecanico() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mecanico.setId(longCount.incrementAndGet());

        // Create the Mecanico
        MecanicoDTO mecanicoDTO = mecanicoMapper.toDto(mecanico);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMecanicoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, mecanicoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(mecanicoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Mecanico in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMecanico() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mecanico.setId(longCount.incrementAndGet());

        // Create the Mecanico
        MecanicoDTO mecanicoDTO = mecanicoMapper.toDto(mecanico);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMecanicoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(mecanicoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Mecanico in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMecanico() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mecanico.setId(longCount.incrementAndGet());

        // Create the Mecanico
        MecanicoDTO mecanicoDTO = mecanicoMapper.toDto(mecanico);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMecanicoMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(mecanicoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Mecanico in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMecanicoWithPatch() throws Exception {
        // Initialize the database
        insertedMecanico = mecanicoRepository.saveAndFlush(mecanico);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the mecanico using partial update
        Mecanico partialUpdatedMecanico = new Mecanico();
        partialUpdatedMecanico.setId(mecanico.getId());

        partialUpdatedMecanico.estado(UPDATED_ESTADO);

        restMecanicoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMecanico.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMecanico))
            )
            .andExpect(status().isOk());

        // Validate the Mecanico in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMecanicoUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedMecanico, mecanico), getPersistedMecanico(mecanico));
    }

    @Test
    @Transactional
    void fullUpdateMecanicoWithPatch() throws Exception {
        // Initialize the database
        insertedMecanico = mecanicoRepository.saveAndFlush(mecanico);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the mecanico using partial update
        Mecanico partialUpdatedMecanico = new Mecanico();
        partialUpdatedMecanico.setId(mecanico.getId());

        partialUpdatedMecanico.estado(UPDATED_ESTADO);

        restMecanicoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMecanico.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMecanico))
            )
            .andExpect(status().isOk());

        // Validate the Mecanico in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMecanicoUpdatableFieldsEquals(partialUpdatedMecanico, getPersistedMecanico(partialUpdatedMecanico));
    }

    @Test
    @Transactional
    void patchNonExistingMecanico() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mecanico.setId(longCount.incrementAndGet());

        // Create the Mecanico
        MecanicoDTO mecanicoDTO = mecanicoMapper.toDto(mecanico);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMecanicoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, mecanicoDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(mecanicoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Mecanico in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMecanico() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mecanico.setId(longCount.incrementAndGet());

        // Create the Mecanico
        MecanicoDTO mecanicoDTO = mecanicoMapper.toDto(mecanico);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMecanicoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(mecanicoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Mecanico in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMecanico() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        mecanico.setId(longCount.incrementAndGet());

        // Create the Mecanico
        MecanicoDTO mecanicoDTO = mecanicoMapper.toDto(mecanico);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMecanicoMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(mecanicoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Mecanico in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMecanico() throws Exception {
        // Initialize the database
        insertedMecanico = mecanicoRepository.saveAndFlush(mecanico);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the mecanico
        restMecanicoMockMvc
            .perform(delete(ENTITY_API_URL_ID, mecanico.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return mecanicoRepository.count();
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

    protected Mecanico getPersistedMecanico(Mecanico mecanico) {
        return mecanicoRepository.findById(mecanico.getId()).orElseThrow();
    }

    protected void assertPersistedMecanicoToMatchAllProperties(Mecanico expectedMecanico) {
        assertMecanicoAllPropertiesEquals(expectedMecanico, getPersistedMecanico(expectedMecanico));
    }

    protected void assertPersistedMecanicoToMatchUpdatableProperties(Mecanico expectedMecanico) {
        assertMecanicoAllUpdatablePropertiesEquals(expectedMecanico, getPersistedMecanico(expectedMecanico));
    }
}
