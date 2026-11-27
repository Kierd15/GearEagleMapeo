package co.edu.sena.geareagle.service;

import co.edu.sena.geareagle.domain.Mecanico;
import co.edu.sena.geareagle.repository.MecanicoRepository;
import co.edu.sena.geareagle.service.dto.MecanicoDTO;
import co.edu.sena.geareagle.service.mapper.MecanicoMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link co.edu.sena.geareagle.domain.Mecanico}.
 */
@Service
@Transactional
public class MecanicoService {

    private static final Logger LOG = LoggerFactory.getLogger(MecanicoService.class);

    private final MecanicoRepository mecanicoRepository;

    private final MecanicoMapper mecanicoMapper;

    public MecanicoService(MecanicoRepository mecanicoRepository, MecanicoMapper mecanicoMapper) {
        this.mecanicoRepository = mecanicoRepository;
        this.mecanicoMapper = mecanicoMapper;
    }

    /**
     * Save a mecanico.
     *
     * @param mecanicoDTO the entity to save.
     * @return the persisted entity.
     */
    public MecanicoDTO save(MecanicoDTO mecanicoDTO) {
        LOG.debug("Request to save Mecanico : {}", mecanicoDTO);
        Mecanico mecanico = mecanicoMapper.toEntity(mecanicoDTO);
        mecanico = mecanicoRepository.save(mecanico);
        return mecanicoMapper.toDto(mecanico);
    }

    /**
     * Update a mecanico.
     *
     * @param mecanicoDTO the entity to save.
     * @return the persisted entity.
     */
    public MecanicoDTO update(MecanicoDTO mecanicoDTO) {
        LOG.debug("Request to update Mecanico : {}", mecanicoDTO);
        Mecanico mecanico = mecanicoMapper.toEntity(mecanicoDTO);
        mecanico = mecanicoRepository.save(mecanico);
        return mecanicoMapper.toDto(mecanico);
    }

    /**
     * Partially update a mecanico.
     *
     * @param mecanicoDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<MecanicoDTO> partialUpdate(MecanicoDTO mecanicoDTO) {
        LOG.debug("Request to partially update Mecanico : {}", mecanicoDTO);

        return mecanicoRepository
            .findById(mecanicoDTO.getId())
            .map(existingMecanico -> {
                mecanicoMapper.partialUpdate(existingMecanico, mecanicoDTO);

                return existingMecanico;
            })
            .map(mecanicoRepository::save)
            .map(mecanicoMapper::toDto);
    }

    /**
     * Get all the mecanicos.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<MecanicoDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all Mecanicos");
        return mecanicoRepository.findAll(pageable).map(mecanicoMapper::toDto);
    }

    /**
     * Get all the mecanicos with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    public Page<MecanicoDTO> findAllWithEagerRelationships(Pageable pageable) {
        return mecanicoRepository.findAllWithEagerRelationships(pageable).map(mecanicoMapper::toDto);
    }

    /**
     * Get one mecanico by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<MecanicoDTO> findOne(Long id) {
        LOG.debug("Request to get Mecanico : {}", id);
        return mecanicoRepository.findOneWithEagerRelationships(id).map(mecanicoMapper::toDto);
    }

    /**
     * Delete the mecanico by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete Mecanico : {}", id);
        mecanicoRepository.deleteById(id);
    }
}
