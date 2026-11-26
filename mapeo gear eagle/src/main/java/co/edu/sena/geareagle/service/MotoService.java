package co.edu.sena.geareagle.service;

import co.edu.sena.geareagle.domain.Moto;
import co.edu.sena.geareagle.repository.MotoRepository;
import co.edu.sena.geareagle.service.dto.MotoDTO;
import co.edu.sena.geareagle.service.mapper.MotoMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link co.edu.sena.geareagle.domain.Moto}.
 */
@Service
@Transactional
public class MotoService {

    private static final Logger LOG = LoggerFactory.getLogger(MotoService.class);

    private final MotoRepository motoRepository;

    private final MotoMapper motoMapper;

    public MotoService(MotoRepository motoRepository, MotoMapper motoMapper) {
        this.motoRepository = motoRepository;
        this.motoMapper = motoMapper;
    }

    /**
     * Save a moto.
     *
     * @param motoDTO the entity to save.
     * @return the persisted entity.
     */
    public MotoDTO save(MotoDTO motoDTO) {
        LOG.debug("Request to save Moto : {}", motoDTO);
        Moto moto = motoMapper.toEntity(motoDTO);
        moto = motoRepository.save(moto);
        return motoMapper.toDto(moto);
    }

    /**
     * Update a moto.
     *
     * @param motoDTO the entity to save.
     * @return the persisted entity.
     */
    public MotoDTO update(MotoDTO motoDTO) {
        LOG.debug("Request to update Moto : {}", motoDTO);
        Moto moto = motoMapper.toEntity(motoDTO);
        moto = motoRepository.save(moto);
        return motoMapper.toDto(moto);
    }

    /**
     * Partially update a moto.
     *
     * @param motoDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<MotoDTO> partialUpdate(MotoDTO motoDTO) {
        LOG.debug("Request to partially update Moto : {}", motoDTO);

        return motoRepository
            .findById(motoDTO.getId())
            .map(existingMoto -> {
                motoMapper.partialUpdate(existingMoto, motoDTO);

                return existingMoto;
            })
            .map(motoRepository::save)
            .map(motoMapper::toDto);
    }

    /**
     * Get all the motos.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<MotoDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all Motos");
        return motoRepository.findAll(pageable).map(motoMapper::toDto);
    }

    /**
     * Get one moto by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<MotoDTO> findOne(Long id) {
        LOG.debug("Request to get Moto : {}", id);
        return motoRepository.findById(id).map(motoMapper::toDto);
    }

    /**
     * Delete the moto by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete Moto : {}", id);
        motoRepository.deleteById(id);
    }
}
