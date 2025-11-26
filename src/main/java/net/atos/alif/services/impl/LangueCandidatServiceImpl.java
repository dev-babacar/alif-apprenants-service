package net.atos.alif.services.impl;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.dto.LangueCandidatDTO;
import net.atos.alif.dto.LangueDTO;
import net.atos.alif.dto.CandidatDTO;
import net.atos.alif.entities.LangueCandidatEntity;
import javax.persistence.EntityNotFoundException;
import net.atos.alif.mappers.LangueCandidatMapper;
import net.atos.alif.mappers.LangueMapper;
import net.atos.alif.mappers.CandidatMapper;
import net.atos.alif.repository.LangueCandidatRepository;
import net.atos.alif.services.LangueCandidatService;
import net.atos.alif.services.LangueService;
import net.atos.alif.services.CandidatService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for mapping {@link LangueCandidatService}
 */
@Slf4j
@Service
public class LangueCandidatServiceImpl implements LangueCandidatService {

    @Autowired
    private LangueCandidatRepository langueCandidatRepository;

    @Autowired
    private LangueCandidatMapper langueCandidatMapper;

    @Autowired
	private LangueMapper langueMapper;

	@Autowired
	private CandidatMapper candidatMapper;

    @Autowired
	private LangueService langueService;

	@Autowired
	private CandidatService candidatService;
	
    @Override
    public LangueCandidatDTO createLangueCandidat(LangueCandidatDTO langueCandidatDTO) throws Exception {
        
		// LangueCandidatDTO object should not be null
		if (langueCandidatDTO == null) {
			throw new Exception("Failed to create LangueCandidat : provided LangueCandidatDTO is null !");
		} else {
            LangueCandidatEntity langueCandidatEntity = langueCandidatMapper.toEntity(langueCandidatDTO);

			// Control the object's fields
			checkFields(langueCandidatDTO);
			
			// From template : service-impl-control-non-feign-client-02-template-java.tpl
			// Set mandatory foreign key LangueEntity
			Long langueId = langueCandidatDTO.getLangueId();
			LangueDTO langueDTO = langueService.findLangueById(langueId);
			if (langueDTO != null) {
				langueCandidatEntity.setLangueEntity(langueMapper.toEntity(langueDTO));
			} else {
				throw new Exception(String.format("Failed to create LangueCandidatEntity : Langue with id %d not found !", langueId));
			}

			// From template : service-impl-control-non-feign-client-02-template-java.tpl
			// Set mandatory foreign key CandidatEntity
			Long candidatId = langueCandidatDTO.getCandidatId();
			CandidatDTO candidatDTO = candidatService.findCandidatById(candidatId);
			if (candidatDTO != null) {
				langueCandidatEntity.setCandidatEntity(candidatMapper.toEntity(candidatDTO));
			} else {
				throw new Exception(String.format("Failed to create LangueCandidatEntity : Candidat with id %d not found !", candidatId));
			}
			
			// Start user code
			
			// End user code

            LangueCandidatEntity createdLangueCandidatEntity = langueCandidatRepository.save(langueCandidatEntity);
            log.info("save() - LangueCandidat with id {} created successfully", createdLangueCandidatEntity.getId());

			// Start user code
			
			// End user code

            return langueCandidatMapper.fromEntity(createdLangueCandidatEntity);
        }
    }

    @Override
    public LangueCandidatDTO findLangueCandidatById(Long id) {
		if (id != null) {
			Optional<LangueCandidatEntity> optionalLangueCandidatEntity = langueCandidatRepository.findById(id);
			if (optionalLangueCandidatEntity.isPresent()) {
				return langueCandidatMapper.fromEntity(optionalLangueCandidatEntity.get());
			}
		}
		return null;
    }

    @Override
    public List<LangueCandidatDTO> findAllLangueCandidats() {
        List<LangueCandidatEntity> langueCandidatEntityList = langueCandidatRepository.findAll();
        List<LangueCandidatDTO> LangueCandidatDTOList = langueCandidatEntityList
                .stream()
                .map(langueCandidatMapper::fromEntity)
                .collect(Collectors.toList());
        log.info("findAll() - {} langueCandidatEntityList found", LangueCandidatDTOList.size());
        return LangueCandidatDTOList;
    }

    @Override
    public LangueCandidatDTO updateLangueCandidat(LangueCandidatDTO langueCandidatDTO) throws Exception {

		// LangueCandidatDTO object should not be null
		if (langueCandidatDTO == null) {
			throw new Exception("Failed to update LangueCandidat : provided LangueCandidatDTO is null !");
		} else {
		
			// Control the object's fields
			checkFields(langueCandidatDTO);

            Long langueCandidatDTOId = langueCandidatDTO.getId();
            LangueCandidatEntity langueCandidatEntity = langueCandidatRepository.findById(langueCandidatDTOId).orElse(null);

            if (langueCandidatEntity == null) {
				throw new Exception(String.format("Failed to update LangueCandidat : LangueCandidat with id %d not found !", langueCandidatDTOId));
			} else {
				
				// Copy attributes
				langueCandidatEntity.setId(langueCandidatDTO.getId());
				langueCandidatEntity.setNiveauEcrit(langueCandidatDTO.getNiveauEcrit());
				langueCandidatEntity.setNiveauOral(langueCandidatDTO.getNiveauOral());
				langueCandidatEntity.setDateSuppression(langueCandidatDTO.getDateSuppression());

				
				// From template : service-impl-control-non-feign-client-02-template-java.tpl
				// Set mandatory foreign key LangueEntity
				Long langueId = langueCandidatDTO.getLangueId();
				log.info("Langue ID récupéré : {}", langueId);
				LangueDTO langueDTO = langueService.findLangueById(langueId);
				log.info("Langue récupérée : {}", langueDTO);
				if (langueDTO != null) {
					langueCandidatEntity.setLangueEntity(langueMapper.toEntity(langueDTO));

				} else {
					throw new Exception(String.format("Failed to update LangueCandidatEntity : Langue with id %d not found !", langueId));
				}

				// From template : service-impl-control-non-feign-client-02-template-java.tpl
				// Set mandatory foreign key CandidatEntity
				Long candidatId = langueCandidatDTO.getCandidatId();
				CandidatDTO candidatDTO = candidatService.findCandidatById(candidatId);
				if (candidatDTO != null) {
					langueCandidatEntity.setCandidatEntity(candidatMapper.toEntity(candidatDTO));
					System.out.println("**************************************");
					log.info("Candidat trouvé : {}", candidatDTO);
					System.out.println("**************************************");

				} else {
					throw new Exception(String.format("Failed to update LangueCandidatEntity : Candidat with id %d not found !", candidatId));
				}

				// Start user code
				
				// End user code
                
                LangueCandidatEntity updatedLangueCandidatEntity = langueCandidatRepository.save(langueCandidatEntity);
                log.info("update() - LangueCandidatEntity with id {} updated successfully", updatedLangueCandidatEntity.getId());

				// Start user code
				
				// End user code

                return langueCandidatMapper.fromEntity(updatedLangueCandidatEntity);
            }
        }
    }

    @Override
    public void deleteLangueCandidat(Long id) {
        if (id != null) {
            LangueCandidatEntity langueCandidatEntity = langueCandidatRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("LangueCandidat with id " + id + " not found"));
            langueCandidatRepository.delete(langueCandidatEntity);
            log.info("delete() - LangueCandidat with id {} deleted successfully", id);
        } else {
            log.error("delete() - Failed to delete LangueCandidat. Id is null");
        }
    }

    @Override
    public boolean existsById(Long id) {
        return findLangueCandidatById(id) != null;
    }
	
	@Override
	public void checkFields(LangueCandidatDTO langueCandidatDTO) throws Exception {
	
		// Check all the mandatory fields should be set
		
		// Check Id
		if (langueCandidatDTO.getId() == null) {
			throw new Exception("Attribute Id of langueCandidatDTO should not be null !");
		}

		// Check NiveauEcrit
		if (langueCandidatDTO.getNiveauEcrit() == null) {
			throw new Exception("Attribute NiveauEcrit of langueCandidatDTO should not be null !");
		}

		// Check NiveauOral
		if (langueCandidatDTO.getNiveauOral() == null) {
			throw new Exception("Attribute NiveauOral of langueCandidatDTO should not be null !");
		}

		// Check langueId
		if (langueCandidatDTO.getLangueId() == null) {
			throw new Exception("Attribute langueId of langueCandidatDTO should not be null !");
		}

		// Check candidatId
		if (langueCandidatDTO.getCandidatId() == null) {
			throw new Exception("Attribute candidatId of langueCandidatDTO should not be null !");
		}
		
		// TODO Check all the unique values
	}
}
