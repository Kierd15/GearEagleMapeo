package co.edu.sena.geareagle.web.rest;

import static co.edu.sena.geareagle.domain.ClienteMotoAsserts.*;
import static co.edu.sena.geareagle.web.rest.TestUtil.createUpdateProxyForBean;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import co.edu.sena.geareagle.IntegrationTest;
import co.edu.sena.geareagle.domain.Cliente;
import co.edu.sena.geareagle.domain.ClienteMoto;
import co.edu.sena.geareagle.domain.Moto;
import co.edu.sena.geareagle.domain.enumeration.Estado;
import co.edu.sena.geareagle.repository.ClienteMotoRepository;
import co.edu.sena.geareagle.service.ClienteMotoService;
import co.edu.sena.geareagle.service.dto.ClienteMotoDTO;
import co.edu.sena.geareagle.service.mapper.ClienteMotoMapper;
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
 * Integration tests for the {@link ClienteMotoResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class ClienteMotoResourceIT {

    private static final Estado DEFAULT_ESTADO = Estado.ACTIVO;
    private static final Estado UPDATED_ESTADO = Estado.INACTIVO;

    private static final String ENTITY_API_URL = "/api/cliente-motos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private ClienteMotoRepository clienteMotoRepository;

    @Mock
    private ClienteMotoRepository clienteMotoRepositoryMock;

    @Autowired
    private ClienteMotoMapper clienteMotoMapper;

    @Mock
    private ClienteMotoService clienteMotoServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restClienteMotoMockMvc;

    private ClienteMoto clienteMoto;

    private ClienteMoto insertedClienteMoto;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ClienteMoto createEntity(EntityManager em) {
        ClienteMoto clienteMoto = new ClienteMoto().estado(DEFAULT_ESTADO);
        // Add required entity
        Cliente cliente;
        if (TestUtil.findAll(em, Cliente.class).isEmpty()) {
            cliente = ClienteResourceIT.createEntity(em);
            em.persist(cliente);
            em.flush();
        } else {
            cliente = TestUtil.findAll(em, Cliente.class).getFirst();
        }
        clienteMoto.setCliente(cliente);
        // Add required entity
        Moto moto;
        if (TestUtil.findAll(em, Moto.class).isEmpty()) {
            moto = MotoResourceIT.createEntity();
            em.persist(moto);
            em.flush();
        } else {
            moto = TestUtil.findAll(em, Moto.class).getFirst();
        }
        clienteMoto.setMoto(moto);
        return clienteMoto;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static ClienteMoto createUpdatedEntity(EntityManager em) {
        ClienteMoto updatedClienteMoto = new ClienteMoto().estado(UPDATED_ESTADO);
        // Add required entity
        Cliente cliente;
        if (TestUtil.findAll(em, Cliente.class).isEmpty()) {
            cliente = ClienteResourceIT.createUpdatedEntity(em);
            em.persist(cliente);
            em.flush();
        } else {
            cliente = TestUtil.findAll(em, Cliente.class).getFirst();
        }
        updatedClienteMoto.setCliente(cliente);
        // Add required entity
        Moto moto;
        if (TestUtil.findAll(em, Moto.class).isEmpty()) {
            moto = MotoResourceIT.createUpdatedEntity();
            em.persist(moto);
            em.flush();
        } else {
            moto = TestUtil.findAll(em, Moto.class).getFirst();
        }
        updatedClienteMoto.setMoto(moto);
        return updatedClienteMoto;
    }

    @BeforeEach
    void initTest() {
        clienteMoto = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedClienteMoto != null) {
            clienteMotoRepository.delete(insertedClienteMoto);
            insertedClienteMoto = null;
        }
    }

    @Test
    @Transactional
    void createClienteMoto() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the ClienteMoto
        ClienteMotoDTO clienteMotoDTO = clienteMotoMapper.toDto(clienteMoto);
        var returnedClienteMotoDTO = om.readValue(
            restClienteMotoMockMvc
                .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(clienteMotoDTO)))
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            ClienteMotoDTO.class
        );

        // Validate the ClienteMoto in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedClienteMoto = clienteMotoMapper.toEntity(returnedClienteMotoDTO);
        assertClienteMotoUpdatableFieldsEquals(returnedClienteMoto, getPersistedClienteMoto(returnedClienteMoto));

        insertedClienteMoto = returnedClienteMoto;
    }

    @Test
    @Transactional
    void createClienteMotoWithExistingId() throws Exception {
        // Create the ClienteMoto with an existing ID
        clienteMoto.setId(1L);
        ClienteMotoDTO clienteMotoDTO = clienteMotoMapper.toDto(clienteMoto);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restClienteMotoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(clienteMotoDTO)))
            .andExpect(status().isBadRequest());

        // Validate the ClienteMoto in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkEstadoIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        clienteMoto.setEstado(null);

        // Create the ClienteMoto, which fails.
        ClienteMotoDTO clienteMotoDTO = clienteMotoMapper.toDto(clienteMoto);

        restClienteMotoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(clienteMotoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllClienteMotos() throws Exception {
        // Initialize the database
        insertedClienteMoto = clienteMotoRepository.saveAndFlush(clienteMoto);

        // Get all the clienteMotoList
        restClienteMotoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(clienteMoto.getId().intValue())))
            .andExpect(jsonPath("$.[*].estado").value(hasItem(DEFAULT_ESTADO.toString())));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllClienteMotosWithEagerRelationshipsIsEnabled() throws Exception {
        when(clienteMotoServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restClienteMotoMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(clienteMotoServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllClienteMotosWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(clienteMotoServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restClienteMotoMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(clienteMotoRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getClienteMoto() throws Exception {
        // Initialize the database
        insertedClienteMoto = clienteMotoRepository.saveAndFlush(clienteMoto);

        // Get the clienteMoto
        restClienteMotoMockMvc
            .perform(get(ENTITY_API_URL_ID, clienteMoto.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(clienteMoto.getId().intValue()))
            .andExpect(jsonPath("$.estado").value(DEFAULT_ESTADO.toString()));
    }

    @Test
    @Transactional
    void getNonExistingClienteMoto() throws Exception {
        // Get the clienteMoto
        restClienteMotoMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingClienteMoto() throws Exception {
        // Initialize the database
        insertedClienteMoto = clienteMotoRepository.saveAndFlush(clienteMoto);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the clienteMoto
        ClienteMoto updatedClienteMoto = clienteMotoRepository.findById(clienteMoto.getId()).orElseThrow();
        // Disconnect from session so that the updates on updatedClienteMoto are not directly saved in db
        em.detach(updatedClienteMoto);
        updatedClienteMoto.estado(UPDATED_ESTADO);
        ClienteMotoDTO clienteMotoDTO = clienteMotoMapper.toDto(updatedClienteMoto);

        restClienteMotoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, clienteMotoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(clienteMotoDTO))
            )
            .andExpect(status().isOk());

        // Validate the ClienteMoto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedClienteMotoToMatchAllProperties(updatedClienteMoto);
    }

    @Test
    @Transactional
    void putNonExistingClienteMoto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        clienteMoto.setId(longCount.incrementAndGet());

        // Create the ClienteMoto
        ClienteMotoDTO clienteMotoDTO = clienteMotoMapper.toDto(clienteMoto);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restClienteMotoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, clienteMotoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(clienteMotoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ClienteMoto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchClienteMoto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        clienteMoto.setId(longCount.incrementAndGet());

        // Create the ClienteMoto
        ClienteMotoDTO clienteMotoDTO = clienteMotoMapper.toDto(clienteMoto);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restClienteMotoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(clienteMotoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ClienteMoto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamClienteMoto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        clienteMoto.setId(longCount.incrementAndGet());

        // Create the ClienteMoto
        ClienteMotoDTO clienteMotoDTO = clienteMotoMapper.toDto(clienteMoto);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restClienteMotoMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(clienteMotoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ClienteMoto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateClienteMotoWithPatch() throws Exception {
        // Initialize the database
        insertedClienteMoto = clienteMotoRepository.saveAndFlush(clienteMoto);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the clienteMoto using partial update
        ClienteMoto partialUpdatedClienteMoto = new ClienteMoto();
        partialUpdatedClienteMoto.setId(clienteMoto.getId());

        restClienteMotoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedClienteMoto.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedClienteMoto))
            )
            .andExpect(status().isOk());

        // Validate the ClienteMoto in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertClienteMotoUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedClienteMoto, clienteMoto),
            getPersistedClienteMoto(clienteMoto)
        );
    }

    @Test
    @Transactional
    void fullUpdateClienteMotoWithPatch() throws Exception {
        // Initialize the database
        insertedClienteMoto = clienteMotoRepository.saveAndFlush(clienteMoto);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the clienteMoto using partial update
        ClienteMoto partialUpdatedClienteMoto = new ClienteMoto();
        partialUpdatedClienteMoto.setId(clienteMoto.getId());

        partialUpdatedClienteMoto.estado(UPDATED_ESTADO);

        restClienteMotoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedClienteMoto.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedClienteMoto))
            )
            .andExpect(status().isOk());

        // Validate the ClienteMoto in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertClienteMotoUpdatableFieldsEquals(partialUpdatedClienteMoto, getPersistedClienteMoto(partialUpdatedClienteMoto));
    }

    @Test
    @Transactional
    void patchNonExistingClienteMoto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        clienteMoto.setId(longCount.incrementAndGet());

        // Create the ClienteMoto
        ClienteMotoDTO clienteMotoDTO = clienteMotoMapper.toDto(clienteMoto);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restClienteMotoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, clienteMotoDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(clienteMotoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ClienteMoto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchClienteMoto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        clienteMoto.setId(longCount.incrementAndGet());

        // Create the ClienteMoto
        ClienteMotoDTO clienteMotoDTO = clienteMotoMapper.toDto(clienteMoto);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restClienteMotoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(clienteMotoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the ClienteMoto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamClienteMoto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        clienteMoto.setId(longCount.incrementAndGet());

        // Create the ClienteMoto
        ClienteMotoDTO clienteMotoDTO = clienteMotoMapper.toDto(clienteMoto);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restClienteMotoMockMvc
            .perform(patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(clienteMotoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the ClienteMoto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteClienteMoto() throws Exception {
        // Initialize the database
        insertedClienteMoto = clienteMotoRepository.saveAndFlush(clienteMoto);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the clienteMoto
        restClienteMotoMockMvc
            .perform(delete(ENTITY_API_URL_ID, clienteMoto.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return clienteMotoRepository.count();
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

    protected ClienteMoto getPersistedClienteMoto(ClienteMoto clienteMoto) {
        return clienteMotoRepository.findById(clienteMoto.getId()).orElseThrow();
    }

    protected void assertPersistedClienteMotoToMatchAllProperties(ClienteMoto expectedClienteMoto) {
        assertClienteMotoAllPropertiesEquals(expectedClienteMoto, getPersistedClienteMoto(expectedClienteMoto));
    }

    protected void assertPersistedClienteMotoToMatchUpdatableProperties(ClienteMoto expectedClienteMoto) {
        assertClienteMotoAllUpdatablePropertiesEquals(expectedClienteMoto, getPersistedClienteMoto(expectedClienteMoto));
    }
}
