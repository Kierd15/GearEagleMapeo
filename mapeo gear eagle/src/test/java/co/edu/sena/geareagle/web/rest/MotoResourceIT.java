package co.edu.sena.geareagle.web.rest;

import static co.edu.sena.geareagle.domain.MotoAsserts.*;
import static co.edu.sena.geareagle.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import co.edu.sena.geareagle.IntegrationTest;
import co.edu.sena.geareagle.domain.Moto;
import co.edu.sena.geareagle.repository.MotoRepository;
import co.edu.sena.geareagle.service.dto.MotoDTO;
import co.edu.sena.geareagle.service.mapper.MotoMapper;
import jakarta.persistence.EntityManager;
import java.util.Random;
import java.util.concurrent.atomic.AtomicLong;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.security.test.context.support.WithMockUser;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.ObjectMapper;

/**
 * Integration tests for the {@link MotoResource} REST controller.
 */
@IntegrationTest
@AutoConfigureMockMvc
@WithMockUser
class MotoResourceIT {

    private static final String DEFAULT_PLACA = "AAAAAAAAAA";
    private static final String UPDATED_PLACA = "BBBBBBBBBB";

    private static final String DEFAULT_MARCA = "AAAAAAAAAA";
    private static final String UPDATED_MARCA = "BBBBBBBBBB";

    private static final String DEFAULT_MODELO = "AAAAAAAAAA";
    private static final String UPDATED_MODELO = "BBBBBBBBBB";

    private static final String ENTITY_API_URL = "/api/motos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private MotoRepository motoRepository;

    @Autowired
    private MotoMapper motoMapper;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restMotoMockMvc;

    private Moto moto;

    private Moto insertedMoto;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Moto createEntity() {
        return new Moto().placa(DEFAULT_PLACA).marca(DEFAULT_MARCA).modelo(DEFAULT_MODELO);
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static Moto createUpdatedEntity() {
        return new Moto().placa(UPDATED_PLACA).marca(UPDATED_MARCA).modelo(UPDATED_MODELO);
    }

    @BeforeEach
    void initTest() {
        moto = createEntity();
    }

    @AfterEach
    void cleanup() {
        if (insertedMoto != null) {
            motoRepository.delete(insertedMoto);
            insertedMoto = null;
        }
    }

    @Test
    @Transactional
    void createMoto() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the Moto
        MotoDTO motoDTO = motoMapper.toDto(moto);
        var returnedMotoDTO = om.readValue(
            restMotoMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(motoDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            MotoDTO.class
        );

        // Validate the Moto in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedMoto = motoMapper.toEntity(returnedMotoDTO);
        assertMotoUpdatableFieldsEquals(returnedMoto, getPersistedMoto(returnedMoto));

        insertedMoto = returnedMoto;
    }

    @Test
    @Transactional
    void createMotoWithExistingId() throws Exception {
        // Create the Moto with an existing ID
        moto.setId(1L);
        MotoDTO motoDTO = motoMapper.toDto(moto);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restMotoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(motoDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Moto in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkPlacaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        moto.setPlaca(null);

        // Create the Moto, which fails.
        MotoDTO motoDTO = motoMapper.toDto(moto);

        restMotoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(motoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkMarcaIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        moto.setMarca(null);

        // Create the Moto, which fails.
        MotoDTO motoDTO = motoMapper.toDto(moto);

        restMotoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(motoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkModeloIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        moto.setModelo(null);

        // Create the Moto, which fails.
        MotoDTO motoDTO = motoMapper.toDto(moto);

        restMotoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(motoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllMotos() throws Exception {
        // Initialize the database
        insertedMoto = motoRepository.saveAndFlush(moto);

        // Get all the motoList
        restMotoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(moto.getId().intValue())))
            .andExpect(jsonPath("$.[*].placa").value(hasItem(DEFAULT_PLACA)))
            .andExpect(jsonPath("$.[*].marca").value(hasItem(DEFAULT_MARCA)))
            .andExpect(jsonPath("$.[*].modelo").value(hasItem(DEFAULT_MODELO)));
    }

    @Test
    @Transactional
    void getMoto() throws Exception {
        // Initialize the database
        insertedMoto = motoRepository.saveAndFlush(moto);

        // Get the moto
        restMotoMockMvc
            .perform(get(ENTITY_API_URL_ID, moto.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(moto.getId().intValue()))
            .andExpect(jsonPath("$.placa").value(DEFAULT_PLACA))
            .andExpect(jsonPath("$.marca").value(DEFAULT_MARCA))
            .andExpect(jsonPath("$.modelo").value(DEFAULT_MODELO));
    }

    @Test
    @Transactional
    void getNonExistingMoto() throws Exception {
        // Get the moto
        restMotoMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingMoto() throws Exception {
        // Initialize the database
        insertedMoto = motoRepository.saveAndFlush(moto);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the moto
        Moto updatedMoto = motoRepository.findById(moto.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedMoto are not directly saved in db
        em.detach(updatedMoto);
        updatedMoto.placa(UPDATED_PLACA).marca(UPDATED_MARCA).modelo(UPDATED_MODELO);
        MotoDTO motoDTO = motoMapper.toDto(updatedMoto);

        restMotoMockMvc
            .perform(put(ENTITY_API_URL_ID, motoDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(motoDTO)))
            .andExpect(status().isOk());

        // Validate the Moto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedMotoToMatchAllProperties(updatedMoto);
    }

    @Test
    @Transactional
    void putNonExistingMoto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        moto.setId(longCount.incrementAndGet());

        // Create the Moto
        MotoDTO motoDTO = motoMapper.toDto(moto);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMotoMockMvc
            .perform(put(ENTITY_API_URL_ID, motoDTO.getId()).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(motoDTO)))
            .andExpect(status().isBadRequest());

        // Validate the Moto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchMoto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        moto.setId(longCount.incrementAndGet());

        // Create the Moto
        MotoDTO motoDTO = motoMapper.toDto(moto);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMotoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(motoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Moto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamMoto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        moto.setId(longCount.incrementAndGet());

        // Create the Moto
        MotoDTO motoDTO = motoMapper.toDto(moto);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMotoMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(motoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Moto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateMotoWithPatch() throws Exception {
        // Initialize the database
        insertedMoto = motoRepository.saveAndFlush(moto);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the moto using partial update
        Moto partialUpdatedMoto = new Moto();
        partialUpdatedMoto.setId(moto.getId());

        partialUpdatedMoto.marca(UPDATED_MARCA);

        restMotoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMoto.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMoto))
            )
            .andExpect(status().isOk());

        // Validate the Moto in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMotoUpdatableFieldsEquals(createUpdateProxyForBean(partialUpdatedMoto, moto), getPersistedMoto(moto));
    }

    @Test
    @Transactional
    void fullUpdateMotoWithPatch() throws Exception {
        // Initialize the database
        insertedMoto = motoRepository.saveAndFlush(moto);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the moto using partial update
        Moto partialUpdatedMoto = new Moto();
        partialUpdatedMoto.setId(moto.getId());

        partialUpdatedMoto.placa(UPDATED_PLACA).marca(UPDATED_MARCA).modelo(UPDATED_MODELO);

        restMotoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedMoto.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedMoto))
            )
            .andExpect(status().isOk());

        // Validate the Moto in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertMotoUpdatableFieldsEquals(partialUpdatedMoto, getPersistedMoto(partialUpdatedMoto));
    }

    @Test
    @Transactional
    void patchNonExistingMoto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        moto.setId(longCount.incrementAndGet());

        // Create the Moto
        MotoDTO motoDTO = motoMapper.toDto(moto);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restMotoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, motoDTO.getId()).contentType("application/merge-patch+json").content(om.writeValueAsBytes(motoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Moto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchMoto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        moto.setId(longCount.incrementAndGet());

        // Create the Moto
        MotoDTO motoDTO = motoMapper.toDto(moto);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMotoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(motoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the Moto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamMoto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        moto.setId(longCount.incrementAndGet());

        // Create the Moto
        MotoDTO motoDTO = motoMapper.toDto(moto);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restMotoMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(motoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the Moto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteMoto() throws Exception {
        // Initialize the database
        insertedMoto = motoRepository.saveAndFlush(moto);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the moto
        restMotoMockMvc
            .perform(delete(ENTITY_API_URL_ID, moto.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return motoRepository.count();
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

    protected Moto getPersistedMoto(Moto moto) {
        return motoRepository.findById(moto.getId()).orElseThrow();
    }

    protected void assertPersistedMotoToMatchAllProperties(Moto expectedMoto) {
        assertMotoAllPropertiesEquals(expectedMoto, getPersistedMoto(expectedMoto));
    }

    protected void assertPersistedMotoToMatchUpdatableProperties(Moto expectedMoto) {
        assertMotoAllUpdatablePropertiesEquals(expectedMoto, getPersistedMoto(expectedMoto));
    }
}
