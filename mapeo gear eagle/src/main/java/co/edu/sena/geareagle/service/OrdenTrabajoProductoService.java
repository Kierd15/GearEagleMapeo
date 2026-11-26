package co.edu.sena.geareagle.service;

import co.edu.sena.geareagle.domain.OrdenTrabajoProducto;
import co.edu.sena.geareagle.repository.OrdenTrabajoProductoRepository;
import co.edu.sena.geareagle.service.dto.OrdenTrabajoProductoDTO;
import co.edu.sena.geareagle.service.mapper.OrdenTrabajoProductoMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link co.edu.sena.geareagle.domain.OrdenTrabajoProducto}.
 */
@Service
@Transactional
public class OrdenTrabajoProductoService {

    private static final Logger LOG = LoggerFactory.getLogger(OrdenTrabajoProductoService.class);

    private final OrdenTrabajoProductoRepository ordenTrabajoProductoRepository;

    private final OrdenTrabajoProductoMapper ordenTrabajoProductoMapper;

    public OrdenTrabajoProductoService(
        OrdenTrabajoProductoRepository ordenTrabajoProductoRepository,
        OrdenTrabajoProductoMapper ordenTrabajoProductoMapper
    ) {
        this.ordenTrabajoProductoRepository = ordenTrabajoProductoRepository;
        this.ordenTrabajoProductoMapper = ordenTrabajoProductoMapper;
    }

    /**
     * Save a ordenTrabajoProducto.
     *
     * @param ordenTrabajoProductoDTO the entity to save.
     * @return the persisted entity.
     */
    public OrdenTrabajoProductoDTO save(OrdenTrabajoProductoDTO ordenTrabajoProductoDTO) {
        LOG.debug("Request to save OrdenTrabajoProducto : {}", ordenTrabajoProductoDTO);
        OrdenTrabajoProducto ordenTrabajoProducto = ordenTrabajoProductoMapper.toEntity(ordenTrabajoProductoDTO);
        ordenTrabajoProducto = ordenTrabajoProductoRepository.save(ordenTrabajoProducto);
        return ordenTrabajoProductoMapper.toDto(ordenTrabajoProducto);
    }

    /**
     * Update a ordenTrabajoProducto.
     *
     * @param ordenTrabajoProductoDTO the entity to save.
     * @return the persisted entity.
     */
    public OrdenTrabajoProductoDTO update(OrdenTrabajoProductoDTO ordenTrabajoProductoDTO) {
        LOG.debug("Request to update OrdenTrabajoProducto : {}", ordenTrabajoProductoDTO);
        OrdenTrabajoProducto ordenTrabajoProducto = ordenTrabajoProductoMapper.toEntity(ordenTrabajoProductoDTO);
        ordenTrabajoProducto = ordenTrabajoProductoRepository.save(ordenTrabajoProducto);
        return ordenTrabajoProductoMapper.toDto(ordenTrabajoProducto);
    }

    /**
     * Partially update a ordenTrabajoProducto.
     *
     * @param ordenTrabajoProductoDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<OrdenTrabajoProductoDTO> partialUpdate(OrdenTrabajoProductoDTO ordenTrabajoProductoDTO) {
        LOG.debug("Request to partially update OrdenTrabajoProducto : {}", ordenTrabajoProductoDTO);

        return ordenTrabajoProductoRepository
            .findById(ordenTrabajoProductoDTO.getId())
            .map(existingOrdenTrabajoProducto -> {
                ordenTrabajoProductoMapper.partialUpdate(existingOrdenTrabajoProducto, ordenTrabajoProductoDTO);

                return existingOrdenTrabajoProducto;
            })
            .map(ordenTrabajoProductoRepository::save)
            .map(ordenTrabajoProductoMapper::toDto);
    }

    /**
     * Get all the ordenTrabajoProductos.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<OrdenTrabajoProductoDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all OrdenTrabajoProductos");
        return ordenTrabajoProductoRepository.findAll(pageable).map(ordenTrabajoProductoMapper::toDto);
    }

    /**
     * Get all the ordenTrabajoProductos with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    public Page<OrdenTrabajoProductoDTO> findAllWithEagerRelationships(Pageable pageable) {
        return ordenTrabajoProductoRepository.findAllWithEagerRelationships(pageable).map(ordenTrabajoProductoMapper::toDto);
    }

    /**
     * Get one ordenTrabajoProducto by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<OrdenTrabajoProductoDTO> findOne(Long id) {
        LOG.debug("Request to get OrdenTrabajoProducto : {}", id);
        return ordenTrabajoProductoRepository.findOneWithEagerRelationships(id).map(ordenTrabajoProductoMapper::toDto);
    }

    /**
     * Delete the ordenTrabajoProducto by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete OrdenTrabajoProducto : {}", id);
        ordenTrabajoProductoRepository.deleteById(id);
    }
}
