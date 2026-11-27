package co.edu.sena.geareagle.service;

import co.edu.sena.geareagle.domain.ClienteMoto;
import co.edu.sena.geareagle.repository.ClienteMotoRepository;
import co.edu.sena.geareagle.service.dto.ClienteMotoDTO;
import co.edu.sena.geareagle.service.mapper.ClienteMotoMapper;
import java.util.Optional;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * Service Implementation for managing {@link co.edu.sena.geareagle.domain.ClienteMoto}.
 */
@Service
@Transactional
public class ClienteMotoService {

    private static final Logger LOG = LoggerFactory.getLogger(ClienteMotoService.class);

    private final ClienteMotoRepository clienteMotoRepository;

    private final ClienteMotoMapper clienteMotoMapper;

    public ClienteMotoService(ClienteMotoRepository clienteMotoRepository, ClienteMotoMapper clienteMotoMapper) {
        this.clienteMotoRepository = clienteMotoRepository;
        this.clienteMotoMapper = clienteMotoMapper;
    }

    /**
     * Save a clienteMoto.
     *
     * @param clienteMotoDTO the entity to save.
     * @return the persisted entity.
     */
    public ClienteMotoDTO save(ClienteMotoDTO clienteMotoDTO) {
        LOG.debug("Request to save ClienteMoto : {}", clienteMotoDTO);
        ClienteMoto clienteMoto = clienteMotoMapper.toEntity(clienteMotoDTO);
        clienteMoto = clienteMotoRepository.save(clienteMoto);
        return clienteMotoMapper.toDto(clienteMoto);
    }

    /**
     * Update a clienteMoto.
     *
     * @param clienteMotoDTO the entity to save.
     * @return the persisted entity.
     */
    public ClienteMotoDTO update(ClienteMotoDTO clienteMotoDTO) {
        LOG.debug("Request to update ClienteMoto : {}", clienteMotoDTO);
        ClienteMoto clienteMoto = clienteMotoMapper.toEntity(clienteMotoDTO);
        clienteMoto = clienteMotoRepository.save(clienteMoto);
        return clienteMotoMapper.toDto(clienteMoto);
    }

    /**
     * Partially update a clienteMoto.
     *
     * @param clienteMotoDTO the entity to update partially.
     * @return the persisted entity.
     */
    public Optional<ClienteMotoDTO> partialUpdate(ClienteMotoDTO clienteMotoDTO) {
        LOG.debug("Request to partially update ClienteMoto : {}", clienteMotoDTO);

        return clienteMotoRepository
            .findById(clienteMotoDTO.getId())
            .map(existingClienteMoto -> {
                clienteMotoMapper.partialUpdate(existingClienteMoto, clienteMotoDTO);

                return existingClienteMoto;
            })
            .map(clienteMotoRepository::save)
            .map(clienteMotoMapper::toDto);
    }

    /**
     * Get all the clienteMotos.
     *
     * @param pageable the pagination information.
     * @return the list of entities.
     */
    @Transactional(readOnly = true)
    public Page<ClienteMotoDTO> findAll(Pageable pageable) {
        LOG.debug("Request to get all ClienteMotos");
        return clienteMotoRepository.findAll(pageable).map(clienteMotoMapper::toDto);
    }

    /**
     * Get all the clienteMotos with eager load of many-to-many relationships.
     *
     * @return the list of entities.
     */
    public Page<ClienteMotoDTO> findAllWithEagerRelationships(Pageable pageable) {
        return clienteMotoRepository.findAllWithEagerRelationships(pageable).map(clienteMotoMapper::toDto);
    }

    /**
     * Get one clienteMoto by id.
     *
     * @param id the id of the entity.
     * @return the entity.
     */
    @Transactional(readOnly = true)
    public Optional<ClienteMotoDTO> findOne(Long id) {
        LOG.debug("Request to get ClienteMoto : {}", id);
        return clienteMotoRepository.findOneWithEagerRelationships(id).map(clienteMotoMapper::toDto);
    }

    /**
     * Delete the clienteMoto by id.
     *
     * @param id the id of the entity.
     */
    public void delete(Long id) {
        LOG.debug("Request to delete ClienteMoto : {}", id);
        clienteMotoRepository.deleteById(id);
    }
}
