package net.atos.alif.services.impl;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.dto.LangueDTO;

import net.atos.alif.entities.LangueEntity;
import javax.persistence.EntityNotFoundException;
import net.atos.alif.mappers.LangueMapper;

import net.atos.alif.repository.LangueRepository;
import net.atos.alif.services.LangueService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for mapping {@link LangueService}
 */
@Slf4j
@Service
public class LangueServiceImpl implements LangueService {

    @Autowired
    private LangueRepository langueRepository;

    @Autowired
    private LangueMapper langueMapper;

    @Override
    public LangueDTO createLangue(LangueDTO langueDTO) throws Exception {
        
		// LangueDTO object should not be null
		if (langueDTO == null) {
			throw new Exception("Failed to create Langue : provided LangueDTO is null !");
		} else {
            LangueEntity langueEntity = langueMapper.toEntity(langueDTO);

			// Control the object's fields
			checkFields(langueDTO);
			
			// Start user code
			
			// End user code

            LangueEntity createdLangueEntity = langueRepository.save(langueEntity);
            log.info("save() - Langue with id {} created successfully", createdLangueEntity.getId());

			// Start user code
			
			// End user code

            return langueMapper.fromEntity(createdLangueEntity);
        }
    }

    @Override
    public LangueDTO findLangueById(Long id) {
		if (id != null) {
			Optional<LangueEntity> optionalLangueEntity = langueRepository.findById(id);
			if (optionalLangueEntity.isPresent()) {
				return langueMapper.fromEntity(optionalLangueEntity.get());
			}
		}
		return null;
    }

    @Override
    public List<LangueDTO> findAllLangues() {
        List<LangueEntity> langueEntityList = langueRepository.findAll();
        List<LangueDTO> LangueDTOList = langueEntityList
                .stream()
                .map(langueMapper::fromEntity)
                .collect(Collectors.toList());
        log.info("findAll() - {} langueEntityList found", LangueDTOList.size());
        return LangueDTOList;
    }

    @Override
    public LangueDTO updateLangue(LangueDTO langueDTO) throws Exception {

		// LangueDTO object should not be null
		if (langueDTO == null) {
			throw new Exception("Failed to update Langue : provided LangueDTO is null !");
		} else {
		
			// Control the object's fields
			checkFields(langueDTO);

            Long langueDTOId = langueDTO.getId();
            LangueEntity langueEntity = langueRepository.findById(langueDTOId).orElse(null);

            if (langueEntity == null) {
				throw new Exception(String.format("Failed to update Langue : Langue with id %d not found !", langueDTOId));
			} else {
				
				// Copy attributes
				langueEntity.setId(langueDTO.getId());
				langueEntity.setLibelle(langueDTO.getLibelle());
				langueEntity.setCodeLangue(langueDTO.getCodeLangue());
				langueEntity.setDateSuppression(langueDTO.getDateSuppression());
				//langueEntity.setLangueCandidatList(langueDTO.getLangueCandidatList());

				
				// Start user code
				
				// End user code
                
                LangueEntity updatedLangueEntity = langueRepository.save(langueEntity);
                log.info("update() - LangueEntity with id {} updated successfully", updatedLangueEntity.getId());

				// Start user code
				
				// End user code

                return langueMapper.fromEntity(updatedLangueEntity);
            }
        }
    }

    @Override
    public void deleteLangue(Long id) {
        if (id != null) {
            LangueEntity langueEntity = langueRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("Langue with id " + id + " not found"));
            langueRepository.delete(langueEntity);
            log.info("delete() - Langue with id {} deleted successfully", id);
        } else {
            log.error("delete() - Failed to delete Langue. Id is null");
        }
    }

    @Override
    public boolean existsById(Long id) {
        return findLangueById(id) != null;
    }
	
	@Override
	public void checkFields(LangueDTO langueDTO) throws Exception {
	
		// Check all the mandatory fields should be set
		
		// Check Id
		if (langueDTO.getId() == null) {
			throw new Exception("Attribute Id of langueDTO should not be null !");
		}

		// Check Libelle
		if (langueDTO.getLibelle() == null) {
			throw new Exception("Attribute Libelle of langueDTO should not be null !");
		}

		// Check CodeLangue
		if (langueDTO.getCodeLangue() == null) {
			throw new Exception("Attribute CodeLangue of langueDTO should not be null !");
		}
		
		// TODO Check all the unique values
	}
}
