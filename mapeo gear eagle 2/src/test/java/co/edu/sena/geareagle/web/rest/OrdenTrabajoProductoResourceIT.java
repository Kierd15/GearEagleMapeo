package co.edu.sena.geareagle.web.rest;

import static co.edu.sena.geareagle.domain.OrdenTrabajoProductoAsserts.*;
import static co.edu.sena.geareagle.web.rest.TestUtil.createUpdateProxyForBean;
import static co.edu.sena.geareagle.web.rest.TestUtil.sameNumber;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.hasItem;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

import co.edu.sena.geareagle.IntegrationTest;
import co.edu.sena.geareagle.domain.OrdenTrabajo;
import co.edu.sena.geareagle.domain.OrdenTrabajoProducto;
import co.edu.sena.geareagle.domain.Producto;
import co.edu.sena.geareagle.repository.OrdenTrabajoProductoRepository;
import co.edu.sena.geareagle.service.OrdenTrabajoProductoService;
import co.edu.sena.geareagle.service.dto.OrdenTrabajoProductoDTO;
import co.edu.sena.geareagle.service.mapper.OrdenTrabajoProductoMapper;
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
 * Integration tests for the {@link OrdenTrabajoProductoResource} REST controller.
 */
@IntegrationTest
@ExtendWith(MockitoExtension.class)
@AutoConfigureMockMvc
@WithMockUser
class OrdenTrabajoProductoResourceIT {

    private static final Integer DEFAULT_CANTIDAD = 1;
    private static final Integer UPDATED_CANTIDAD = 2;

    private static final BigDecimal DEFAULT_PRECIO_UNITARIO = new BigDecimal(1);
    private static final BigDecimal UPDATED_PRECIO_UNITARIO = new BigDecimal(2);

    private static final String ENTITY_API_URL = "/api/orden-trabajo-productos";
    private static final String ENTITY_API_URL_ID = ENTITY_API_URL + "/{id}";

    private static final Random random = new Random();
    private static final AtomicLong longCount = new AtomicLong(random.nextInt() + 2L * Integer.MAX_VALUE);

    @Autowired
    private ObjectMapper om;

    @Autowired
    private OrdenTrabajoProductoRepository ordenTrabajoProductoRepository;

    @Mock
    private OrdenTrabajoProductoRepository ordenTrabajoProductoRepositoryMock;

    @Autowired
    private OrdenTrabajoProductoMapper ordenTrabajoProductoMapper;

    @Mock
    private OrdenTrabajoProductoService ordenTrabajoProductoServiceMock;

    @Autowired
    private EntityManager em;

    @Autowired
    private MockMvc restOrdenTrabajoProductoMockMvc;

    private OrdenTrabajoProducto ordenTrabajoProducto;

    private OrdenTrabajoProducto insertedOrdenTrabajoProducto;

    /**
     * Create an entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static OrdenTrabajoProducto createEntity(EntityManager em) {
        OrdenTrabajoProducto ordenTrabajoProducto = new OrdenTrabajoProducto()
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
        ordenTrabajoProducto.setOrdenTrabajo(ordenTrabajo);
        // Add required entity
        Producto producto;
        if (TestUtil.findAll(em, Producto.class).isEmpty()) {
            producto = ProductoResourceIT.createEntity();
            em.persist(producto);
            em.flush();
        } else {
            producto = TestUtil.findAll(em, Producto.class).getFirst();
        }
        ordenTrabajoProducto.setProducto(producto);
        return ordenTrabajoProducto;
    }

    /**
     * Create an updated entity for this test.
     *
     * This is a static method, as tests for other entities might also need it,
     * if they test an entity which requires the current entity.
     */
    public static OrdenTrabajoProducto createUpdatedEntity(EntityManager em) {
        OrdenTrabajoProducto updatedOrdenTrabajoProducto = new OrdenTrabajoProducto()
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
        updatedOrdenTrabajoProducto.setOrdenTrabajo(ordenTrabajo);
        // Add required entity
        Producto producto;
        if (TestUtil.findAll(em, Producto.class).isEmpty()) {
            producto = ProductoResourceIT.createUpdatedEntity();
            em.persist(producto);
            em.flush();
        } else {
            producto = TestUtil.findAll(em, Producto.class).getFirst();
        }
        updatedOrdenTrabajoProducto.setProducto(producto);
        return updatedOrdenTrabajoProducto;
    }

    @BeforeEach
    void initTest() {
        ordenTrabajoProducto = createEntity(em);
    }

    @AfterEach
    void cleanup() {
        if (insertedOrdenTrabajoProducto != null) {
            ordenTrabajoProductoRepository.delete(insertedOrdenTrabajoProducto);
            insertedOrdenTrabajoProducto = null;
        }
    }

    @Test
    @Transactional
    void createOrdenTrabajoProducto() throws Exception {
        long databaseSizeBeforeCreate = getRepositoryCount();
        // Create the OrdenTrabajoProducto
        OrdenTrabajoProductoDTO ordenTrabajoProductoDTO = ordenTrabajoProductoMapper.toDto(ordenTrabajoProducto);
        var returnedOrdenTrabajoProductoDTO = om.readValue(
            restOrdenTrabajoProductoMockMvc
                .perform(
                    post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ordenTrabajoProductoDTO))
                )
                .andExpect(status().isCreated())
                .andReturn()
                .getResponse()
                .getContentAsString(),
            OrdenTrabajoProductoDTO.class
        );

        // Validate the OrdenTrabajoProducto in the database
        assertIncrementedRepositoryCount(databaseSizeBeforeCreate);
        var returnedOrdenTrabajoProducto = ordenTrabajoProductoMapper.toEntity(returnedOrdenTrabajoProductoDTO);
        assertOrdenTrabajoProductoUpdatableFieldsEquals(
            returnedOrdenTrabajoProducto,
            getPersistedOrdenTrabajoProducto(returnedOrdenTrabajoProducto)
        );

        insertedOrdenTrabajoProducto = returnedOrdenTrabajoProducto;
    }

    @Test
    @Transactional
    void createOrdenTrabajoProductoWithExistingId() throws Exception {
        // Create the OrdenTrabajoProducto with an existing ID
        ordenTrabajoProducto.setId(1L);
        OrdenTrabajoProductoDTO ordenTrabajoProductoDTO = ordenTrabajoProductoMapper.toDto(ordenTrabajoProducto);

        long databaseSizeBeforeCreate = getRepositoryCount();

        // An entity with an existing ID cannot be created, so this API call must fail
        restOrdenTrabajoProductoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ordenTrabajoProductoDTO)))
            .andExpect(status().isBadRequest());

        // Validate the OrdenTrabajoProducto in the database
        assertSameRepositoryCount(databaseSizeBeforeCreate);
    }

    @Test
    @Transactional
    void checkCantidadIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        ordenTrabajoProducto.setCantidad(null);

        // Create the OrdenTrabajoProducto, which fails.
        OrdenTrabajoProductoDTO ordenTrabajoProductoDTO = ordenTrabajoProductoMapper.toDto(ordenTrabajoProducto);

        restOrdenTrabajoProductoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ordenTrabajoProductoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void checkPrecioUnitarioIsRequired() throws Exception {
        long databaseSizeBeforeTest = getRepositoryCount();
        // set the field null
        ordenTrabajoProducto.setPrecioUnitario(null);

        // Create the OrdenTrabajoProducto, which fails.
        OrdenTrabajoProductoDTO ordenTrabajoProductoDTO = ordenTrabajoProductoMapper.toDto(ordenTrabajoProducto);

        restOrdenTrabajoProductoMockMvc
            .perform(post(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ordenTrabajoProductoDTO)))
            .andExpect(status().isBadRequest());

        assertSameRepositoryCount(databaseSizeBeforeTest);
    }

    @Test
    @Transactional
    void getAllOrdenTrabajoProductos() throws Exception {
        // Initialize the database
        insertedOrdenTrabajoProducto = ordenTrabajoProductoRepository.saveAndFlush(ordenTrabajoProducto);

        // Get all the ordenTrabajoProductoList
        restOrdenTrabajoProductoMockMvc
            .perform(get(ENTITY_API_URL + "?sort=id,desc"))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.[*].id").value(hasItem(ordenTrabajoProducto.getId().intValue())))
            .andExpect(jsonPath("$.[*].cantidad").value(hasItem(DEFAULT_CANTIDAD)))
            .andExpect(jsonPath("$.[*].precioUnitario").value(hasItem(sameNumber(DEFAULT_PRECIO_UNITARIO))));
    }

    @SuppressWarnings({ "unchecked" })
    void getAllOrdenTrabajoProductosWithEagerRelationshipsIsEnabled() throws Exception {
        when(ordenTrabajoProductoServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restOrdenTrabajoProductoMockMvc.perform(get(ENTITY_API_URL + "?eagerload=true")).andExpect(status().isOk());

        verify(ordenTrabajoProductoServiceMock, times(1)).findAllWithEagerRelationships(any());
    }

    @SuppressWarnings({ "unchecked" })
    void getAllOrdenTrabajoProductosWithEagerRelationshipsIsNotEnabled() throws Exception {
        when(ordenTrabajoProductoServiceMock.findAllWithEagerRelationships(any())).thenReturn(new PageImpl(new ArrayList<>()));

        restOrdenTrabajoProductoMockMvc.perform(get(ENTITY_API_URL + "?eagerload=false")).andExpect(status().isOk());
        verify(ordenTrabajoProductoRepositoryMock, times(1)).findAll(any(Pageable.class));
    }

    @Test
    @Transactional
    void getOrdenTrabajoProducto() throws Exception {
        // Initialize the database
        insertedOrdenTrabajoProducto = ordenTrabajoProductoRepository.saveAndFlush(ordenTrabajoProducto);

        // Get the ordenTrabajoProducto
        restOrdenTrabajoProductoMockMvc
            .perform(get(ENTITY_API_URL_ID, ordenTrabajoProducto.getId()))
            .andExpect(status().isOk())
            .andExpect(content().contentType(MediaType.APPLICATION_JSON_VALUE))
            .andExpect(jsonPath("$.id").value(ordenTrabajoProducto.getId().intValue()))
            .andExpect(jsonPath("$.cantidad").value(DEFAULT_CANTIDAD))
            .andExpect(jsonPath("$.precioUnitario").value(sameNumber(DEFAULT_PRECIO_UNITARIO)));
    }

    @Test
    @Transactional
    void getNonExistingOrdenTrabajoProducto() throws Exception {
        // Get the ordenTrabajoProducto
        restOrdenTrabajoProductoMockMvc.perform(get(ENTITY_API_URL_ID, Long.MAX_VALUE)).andExpect(status().isNotFound());
    }

    @Test
    @Transactional
    void putExistingOrdenTrabajoProducto() throws Exception {
        // Initialize the database
        insertedOrdenTrabajoProducto = ordenTrabajoProductoRepository.saveAndFlush(ordenTrabajoProducto);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the ordenTrabajoProducto
        OrdenTrabajoProducto updatedOrdenTrabajoProducto = ordenTrabajoProductoRepository
            .findById(ordenTrabajoProducto.getId())
            .orElseThrow();
        // Disconnect from session so that the updates on updatedOrdenTrabajoProducto are not directly saved in db
        em.detach(updatedOrdenTrabajoProducto);
        updatedOrdenTrabajoProducto.cantidad(UPDATED_CANTIDAD).precioUnitario(UPDATED_PRECIO_UNITARIO);
        OrdenTrabajoProductoDTO ordenTrabajoProductoDTO = ordenTrabajoProductoMapper.toDto(updatedOrdenTrabajoProducto);

        restOrdenTrabajoProductoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, ordenTrabajoProductoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(ordenTrabajoProductoDTO))
            )
            .andExpect(status().isOk());

        // Validate the OrdenTrabajoProducto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertPersistedOrdenTrabajoProductoToMatchAllProperties(updatedOrdenTrabajoProducto);
    }

    @Test
    @Transactional
    void putNonExistingOrdenTrabajoProducto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ordenTrabajoProducto.setId(longCount.incrementAndGet());

        // Create the OrdenTrabajoProducto
        OrdenTrabajoProductoDTO ordenTrabajoProductoDTO = ordenTrabajoProductoMapper.toDto(ordenTrabajoProducto);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restOrdenTrabajoProductoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, ordenTrabajoProductoDTO.getId())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(ordenTrabajoProductoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OrdenTrabajoProducto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithIdMismatchOrdenTrabajoProducto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ordenTrabajoProducto.setId(longCount.incrementAndGet());

        // Create the OrdenTrabajoProducto
        OrdenTrabajoProductoDTO ordenTrabajoProductoDTO = ordenTrabajoProductoMapper.toDto(ordenTrabajoProducto);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOrdenTrabajoProductoMockMvc
            .perform(
                put(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(om.writeValueAsBytes(ordenTrabajoProductoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OrdenTrabajoProducto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void putWithMissingIdPathParamOrdenTrabajoProducto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ordenTrabajoProducto.setId(longCount.incrementAndGet());

        // Create the OrdenTrabajoProducto
        OrdenTrabajoProductoDTO ordenTrabajoProductoDTO = ordenTrabajoProductoMapper.toDto(ordenTrabajoProducto);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOrdenTrabajoProductoMockMvc
            .perform(put(ENTITY_API_URL).contentType(MediaType.APPLICATION_JSON).content(om.writeValueAsBytes(ordenTrabajoProductoDTO)))
            .andExpect(status().isMethodNotAllowed());

        // Validate the OrdenTrabajoProducto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void partialUpdateOrdenTrabajoProductoWithPatch() throws Exception {
        // Initialize the database
        insertedOrdenTrabajoProducto = ordenTrabajoProductoRepository.saveAndFlush(ordenTrabajoProducto);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the ordenTrabajoProducto using partial update
        OrdenTrabajoProducto partialUpdatedOrdenTrabajoProducto = new OrdenTrabajoProducto();
        partialUpdatedOrdenTrabajoProducto.setId(ordenTrabajoProducto.getId());

        restOrdenTrabajoProductoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedOrdenTrabajoProducto.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedOrdenTrabajoProducto))
            )
            .andExpect(status().isOk());

        // Validate the OrdenTrabajoProducto in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertOrdenTrabajoProductoUpdatableFieldsEquals(
            createUpdateProxyForBean(partialUpdatedOrdenTrabajoProducto, ordenTrabajoProducto),
            getPersistedOrdenTrabajoProducto(ordenTrabajoProducto)
        );
    }

    @Test
    @Transactional
    void fullUpdateOrdenTrabajoProductoWithPatch() throws Exception {
        // Initialize the database
        insertedOrdenTrabajoProducto = ordenTrabajoProductoRepository.saveAndFlush(ordenTrabajoProducto);

        long databaseSizeBeforeUpdate = getRepositoryCount();

        // Update the ordenTrabajoProducto using partial update
        OrdenTrabajoProducto partialUpdatedOrdenTrabajoProducto = new OrdenTrabajoProducto();
        partialUpdatedOrdenTrabajoProducto.setId(ordenTrabajoProducto.getId());

        partialUpdatedOrdenTrabajoProducto.cantidad(UPDATED_CANTIDAD).precioUnitario(UPDATED_PRECIO_UNITARIO);

        restOrdenTrabajoProductoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, partialUpdatedOrdenTrabajoProducto.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(partialUpdatedOrdenTrabajoProducto))
            )
            .andExpect(status().isOk());

        // Validate the OrdenTrabajoProducto in the database

        assertSameRepositoryCount(databaseSizeBeforeUpdate);
        assertOrdenTrabajoProductoUpdatableFieldsEquals(
            partialUpdatedOrdenTrabajoProducto,
            getPersistedOrdenTrabajoProducto(partialUpdatedOrdenTrabajoProducto)
        );
    }

    @Test
    @Transactional
    void patchNonExistingOrdenTrabajoProducto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ordenTrabajoProducto.setId(longCount.incrementAndGet());

        // Create the OrdenTrabajoProducto
        OrdenTrabajoProductoDTO ordenTrabajoProductoDTO = ordenTrabajoProductoMapper.toDto(ordenTrabajoProducto);

        // If the entity doesn't have an ID, it will throw BadRequestAlertException
        restOrdenTrabajoProductoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, ordenTrabajoProductoDTO.getId())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(ordenTrabajoProductoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OrdenTrabajoProducto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithIdMismatchOrdenTrabajoProducto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ordenTrabajoProducto.setId(longCount.incrementAndGet());

        // Create the OrdenTrabajoProducto
        OrdenTrabajoProductoDTO ordenTrabajoProductoDTO = ordenTrabajoProductoMapper.toDto(ordenTrabajoProducto);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOrdenTrabajoProductoMockMvc
            .perform(
                patch(ENTITY_API_URL_ID, longCount.incrementAndGet())
                    .contentType("application/merge-patch+json")
                    .content(om.writeValueAsBytes(ordenTrabajoProductoDTO))
            )
            .andExpect(status().isBadRequest());

        // Validate the OrdenTrabajoProducto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void patchWithMissingIdPathParamOrdenTrabajoProducto() throws Exception {
        long databaseSizeBeforeUpdate = getRepositoryCount();
        ordenTrabajoProducto.setId(longCount.incrementAndGet());

        // Create the OrdenTrabajoProducto
        OrdenTrabajoProductoDTO ordenTrabajoProductoDTO = ordenTrabajoProductoMapper.toDto(ordenTrabajoProducto);

        // If url ID doesn't match entity ID, it will throw BadRequestAlertException
        restOrdenTrabajoProductoMockMvc
            .perform(
                patch(ENTITY_API_URL).contentType("application/merge-patch+json").content(om.writeValueAsBytes(ordenTrabajoProductoDTO))
            )
            .andExpect(status().isMethodNotAllowed());

        // Validate the OrdenTrabajoProducto in the database
        assertSameRepositoryCount(databaseSizeBeforeUpdate);
    }

    @Test
    @Transactional
    void deleteOrdenTrabajoProducto() throws Exception {
        // Initialize the database
        insertedOrdenTrabajoProducto = ordenTrabajoProductoRepository.saveAndFlush(ordenTrabajoProducto);

        long databaseSizeBeforeDelete = getRepositoryCount();

        // Delete the ordenTrabajoProducto
        restOrdenTrabajoProductoMockMvc
            .perform(delete(ENTITY_API_URL_ID, ordenTrabajoProducto.getId()).accept(MediaType.APPLICATION_JSON))
            .andExpect(status().isNoContent());

        // Validate the database contains one less item
        assertDecrementedRepositoryCount(databaseSizeBeforeDelete);
    }

    protected long getRepositoryCount() {
        return ordenTrabajoProductoRepository.count();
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

    protected OrdenTrabajoProducto getPersistedOrdenTrabajoProducto(OrdenTrabajoProducto ordenTrabajoProducto) {
        return ordenTrabajoProductoRepository.findById(ordenTrabajoProducto.getId()).orElseThrow();
    }

    protected void assertPersistedOrdenTrabajoProductoToMatchAllProperties(OrdenTrabajoProducto expectedOrdenTrabajoProducto) {
        assertOrdenTrabajoProductoAllPropertiesEquals(
            expectedOrdenTrabajoProducto,
            getPersistedOrdenTrabajoProducto(expectedOrdenTrabajoProducto)
        );
    }

    protected void assertPersistedOrdenTrabajoProductoToMatchUpdatableProperties(OrdenTrabajoProducto expectedOrdenTrabajoProducto) {
        assertOrdenTrabajoProductoAllUpdatablePropertiesEquals(
            expectedOrdenTrabajoProducto,
            getPersistedOrdenTrabajoProducto(expectedOrdenTrabajoProducto)
        );
    }
}
