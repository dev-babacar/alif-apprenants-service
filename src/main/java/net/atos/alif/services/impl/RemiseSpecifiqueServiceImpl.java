package net.atos.alif.services.impl;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.dto.RemiseSpecifiqueDTO;
import net.atos.alif.clients.dto.MensualiteDTO;
import net.atos.alif.entities.RemiseSpecifiqueEntity;
import javax.persistence.EntityNotFoundException;
import net.atos.alif.mappers.RemiseSpecifiqueMapper;

import net.atos.alif.repository.RemiseSpecifiqueRepository;
import net.atos.alif.services.RemiseSpecifiqueService;

import net.atos.alif.clients.MensualiteFeignClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for mapping {@link RemiseSpecifiqueService}
 */
@Slf4j
@Service
public class RemiseSpecifiqueServiceImpl implements RemiseSpecifiqueService {

    @Autowired
    private RemiseSpecifiqueRepository remiseSpecifiqueRepository;

    @Autowired
    private RemiseSpecifiqueMapper remiseSpecifiqueMapper;

	@Autowired
	private MensualiteFeignClient mensualiteFeignClient;

    @Override
    public RemiseSpecifiqueDTO createRemiseSpecifique(RemiseSpecifiqueDTO remiseSpecifiqueDTO) throws Exception {
        
		// RemiseSpecifiqueDTO object should not be null
		if (remiseSpecifiqueDTO == null) {
			throw new Exception("Failed to create RemiseSpecifique : provided RemiseSpecifiqueDTO is null !");
		} else {
            RemiseSpecifiqueEntity remiseSpecifiqueEntity = remiseSpecifiqueMapper.toEntity(remiseSpecifiqueDTO);

			// Control the object's fields
			checkFields(remiseSpecifiqueDTO);
			
			// From template : service-impl-control-feign-client-02-template-java.tpl
			// Set mandatory foreign key MensualiteEntity
			MensualiteDTO mensualiteDTO = null;
			if (mensualiteFeignClient != null) {
				Long mensualiteId = remiseSpecifiqueDTO.getMensualiteId();
				mensualiteDTO = mensualiteFeignClient.findMensualiteById(mensualiteId).getBody();
				if (mensualiteDTO != null) {
					remiseSpecifiqueEntity.setMensualiteId(mensualiteId);
				} else {
					throw new Exception(String.format("Failed to create RemiseSpecifiqueEntity : Mensualite with id %d not found !", mensualiteId));
				}
			} else {
				throw new Exception(String.format("Failed to create RemiseSpecifiqueEntity : Mensualite feign client not loaded !"));
			}
			
			// Start user code
			
			// End user code

            RemiseSpecifiqueEntity createdRemiseSpecifiqueEntity = remiseSpecifiqueRepository.save(remiseSpecifiqueEntity);
            log.info("save() - RemiseSpecifique with id {} created successfully", createdRemiseSpecifiqueEntity.getId());

			// Start user code
			
			// End user code

            return remiseSpecifiqueMapper.fromEntity(createdRemiseSpecifiqueEntity);
        }
    }

    @Override
    public RemiseSpecifiqueDTO findRemiseSpecifiqueById(Long id) {
		if (id != null) {
			Optional<RemiseSpecifiqueEntity> optionalRemiseSpecifiqueEntity = remiseSpecifiqueRepository.findById(id);
			if (optionalRemiseSpecifiqueEntity.isPresent()) {
				return remiseSpecifiqueMapper.fromEntity(optionalRemiseSpecifiqueEntity.get());
			}
		}
		return null;
    }

    @Override
    public List<RemiseSpecifiqueDTO> findAllRemiseSpecifiques() {
        List<RemiseSpecifiqueEntity> remiseSpecifiqueEntityList = remiseSpecifiqueRepository.findAll();
        List<RemiseSpecifiqueDTO> RemiseSpecifiqueDTOList = remiseSpecifiqueEntityList
                .stream()
                .map(remiseSpecifiqueMapper::fromEntity)
                .collect(Collectors.toList());
        log.info("findAll() - {} remiseSpecifiqueEntityList found", RemiseSpecifiqueDTOList.size());
        return RemiseSpecifiqueDTOList;
    }

    @Override
    public RemiseSpecifiqueDTO updateRemiseSpecifique(RemiseSpecifiqueDTO remiseSpecifiqueDTO) throws Exception {

		// RemiseSpecifiqueDTO object should not be null
		if (remiseSpecifiqueDTO == null) {
			throw new Exception("Failed to update RemiseSpecifique : provided RemiseSpecifiqueDTO is null !");
		} else {
		
			// Control the object's fields
			checkFields(remiseSpecifiqueDTO);

            Long remiseSpecifiqueDTOId = remiseSpecifiqueDTO.getId();
            RemiseSpecifiqueEntity remiseSpecifiqueEntity = remiseSpecifiqueRepository.findById(remiseSpecifiqueDTOId).orElse(null);

            if (remiseSpecifiqueEntity == null) {
				throw new Exception(String.format("Failed to update RemiseSpecifique : RemiseSpecifique with id %d not found !", remiseSpecifiqueDTOId));
			} else {
				
				// Copy attributes
				
				// From template : service-impl-control-feign-client-02-template-java.tpl
				// Set mandatory foreign key MensualiteEntity
				MensualiteDTO mensualiteDTO = null;
				if (mensualiteFeignClient != null) {
					Long mensualiteId = remiseSpecifiqueDTO.getMensualiteId();
					mensualiteDTO = mensualiteFeignClient.findMensualiteById(mensualiteId).getBody();
					if (mensualiteDTO != null) {
						remiseSpecifiqueEntity.setMensualiteId(mensualiteId);
					} else {
						throw new Exception(String.format("Failed to update RemiseSpecifiqueEntity : Mensualite with id %d not found !", mensualiteId));
					}
				} else {
					throw new Exception(String.format("Failed to update RemiseSpecifiqueEntity : Mensualite feign client not loaded !"));
				}

				// Start user code
				
				// End user code
                
                RemiseSpecifiqueEntity updatedRemiseSpecifiqueEntity = remiseSpecifiqueRepository.save(remiseSpecifiqueEntity);
                log.info("update() - RemiseSpecifiqueEntity with id {} updated successfully", updatedRemiseSpecifiqueEntity.getId());

				// Start user code
				
				// End user code

                return remiseSpecifiqueMapper.fromEntity(updatedRemiseSpecifiqueEntity);
            }
        }
    }

    @Override
    public void deleteRemiseSpecifique(Long id) {
        if (id != null) {
            RemiseSpecifiqueEntity remiseSpecifiqueEntity = remiseSpecifiqueRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("RemiseSpecifique with id " + id + " not found"));
            remiseSpecifiqueRepository.delete(remiseSpecifiqueEntity);
            log.info("delete() - RemiseSpecifique with id {} deleted successfully", id);
        } else {
            log.error("delete() - Failed to delete RemiseSpecifique. Id is null");
        }
    }

    @Override
    public boolean existsById(Long id) {
        return findRemiseSpecifiqueById(id) != null;
    }
	
	@Override
	public void checkFields(RemiseSpecifiqueDTO remiseSpecifiqueDTO) throws Exception {
	
		// Check all the mandatory fields should be set
		
				// Check mensualiteId
		if (remiseSpecifiqueDTO.getMensualiteId() == null) {
			throw new Exception("Attribute mensualiteId of remiseSpecifiqueDTO should not be null !");
		}
		
		// TODO Check all the unique values
	}
}
