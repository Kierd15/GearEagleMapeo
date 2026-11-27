package co.edu.sena.geareagle.service;

import co.edu.sena.geareagle.domain.OrdenTrabajoServicio;
import co.edu.sena.geareagle.repository.OrdenTrabajoServicioRepository;
import co.edu.sena.geareagle.service.dto.OrdenTrabajoServicioDTO;
import co.edu.sena.geareagle.service.mapper.OrdenTrabajoServicioMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link co.edu.sena.geareagle.domain.OrdenTrabajoServicio}.
 */
@Service
@Transactional
public class OrdenTrabajoServicioService {

    private static final Logger LOG = LoggerFactory.getLogger(OrdenTrabajoServicioService.class);

    private final OrdenTrabajoServicioRepository ordenTrabajoServicioRepository;

    private final OrdenTrabajoServicioMapper ordenTrabajoServicioMapper;

    public OrdenTrabajoServicioService(
        OrdenTrabajoServicioRepository ordenTrabajoServicioRepository,
        OrdenTrabajoServicioMapper ordenTrabajoServicioMapper
    ) {
        this.ordenTrabajoServicioRepository = ordenTrabajoServicioRepository;
        this.ordenTrabajoServicioMapper = ordenTrabajoServicioMapper;
    }

    /**
     * Save a ordenTrabajoServicio.
     *
     * @param ordenTrabajoServicioDTO the entity to save.
     * @return the persisted entity.
     */
    public OrdenTrabajoServicioDTO save(OrdenTrabajoServicioDTO ordenTrabajoServicioDTO) {
        LOG.debug("Request to save OrdenTrabajoServicio : {}", ordenTrabajoServicioDTO);
        OrdenTrabajoServicio ordenTrabajoServicio = ordenTrabajoServicioMapper.toEntity(ordenTrabajoServicioDTO);
        ordenTrabajoServicio = ordenTrabajoServicioRepository.save(ordenTrabajoServicio);
        return ordenTrabajoServicioMapper.toDto(ordenTrabajoServicio);
    }

    /**
     * Update a ordenTrabajoServicio.
     *
     * @param ordenTrabajoServicioDTO the entity to save.
     * @return the persisted entity.
     */
    public OrdenTrabajoServicioDTO update(OrdenTrabajoServicioDTO ordenTrabajoServicioDTO) {
        LOG.debug("Request to update OrdenTrabajoServicio : {}", ordenTrabajoServicioDTO);
        OrdenTrabajoServicio ordenTrabajoServicio = ordenTrabajoServicioMapper.toEntity(ordenTrabajoServicioDTO);
        ordenTrabajoServicio = ordenTrabajoServicioRepository.save(ordenTrabajoServicio);
        return ordenTrabajoServicioMapper.toDto(ordenTrabajoServicio);
    }

    /**
     * Partially update a ordenTrabajoServicio.
     *
     * @param ordenTrabajoServicioDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<OrdenTrabajoServicioDTO> partialUpdate(OrdenTrabajoServicioDTO ordenTrabajoServicioDTO) {
        LOG.debug("Request to partially update OrdenTrabajoServicio : {}", ordenTrabajoServicioDTO);

        return ordenTrabajoServicioRepository
            .findById(ordenTrabajoServicioDTO.getId())
            .map(existingOrdenTrabajoServicio -> {
                ordenTrabajoServicioMapper.partialUpdate(existingOrdenTrabajoServicio, ordenTrabajoServicioDTO);

                return existingOrdenTrabajoServicio;
            })
            .map(ordenTrabajoServicioRepository::save)
            .map(ordenTrabajoServicioMapper::toDto);
    }

    /**
     * Get all the ordenTrabajoServicios.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<OrdenTrabajoServicioDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all OrdenTrabajoServicios");
        return ordenTrabajoServicioRepository.findAll(pageable).map(ordenTrabajoServicioMapper::toDto);
    }

    /**
     * Get all the ordenTrabajoServicios with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    public Page<OrdenTrabajoServicioDTO> findAllWithEagerRelationships(Pageable pageable) {
        return ordenTrabajoServicioRepository.findAllWithEagerRelationships(pageable).map(ordenTrabajoServicioMapper::toDto);
    }

    /**
     * Get one ordenTrabajoServicio by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<OrdenTrabajoServicioDTO> findOne(Long id) {
        LOG.debug("Request to get OrdenTrabajoServicio : {}", id);
        return ordenTrabajoServicioRepository.findOneWithEagerRelationships(id).map(ordenTrabajoServicioMapper::toDto);
    }

    /**
     * Delete the ordenTrabajoServicio by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete OrdenTrabajoServicio : {}", id);
        ordenTrabajoServicioRepository.deleteById(id);
    }
}
