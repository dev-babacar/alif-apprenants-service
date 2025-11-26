package net.atos.alif.services.impl;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.dto.InscriptionDTO;
import net.atos.alif.dto.CandidatDTO;
import net.atos.alif.entities.InscriptionEntity;
import javax.persistence.EntityNotFoundException;
import net.atos.alif.mappers.InscriptionMapper;
import net.atos.alif.mappers.CandidatMapper;
import net.atos.alif.repository.InscriptionRepository;
import net.atos.alif.services.InscriptionService;
import net.atos.alif.services.CandidatService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for mapping {@link InscriptionService}
 */
@Slf4j
@Service
public class InscriptionServiceImpl implements InscriptionService {

    @Autowired
    private InscriptionRepository inscriptionRepository;

    @Autowired
    private InscriptionMapper inscriptionMapper;

    @Autowired
	private CandidatMapper candidatMapper;

    @Autowired
	private CandidatService candidatService;
	
    @Override
    public InscriptionDTO createInscription(InscriptionDTO inscriptionDTO) throws Exception {
        
		// InscriptionDTO object should not be null
		if (inscriptionDTO == null) {
			throw new Exception("Failed to create Inscription : provided InscriptionDTO is null !");
		} else {
            InscriptionEntity inscriptionEntity = inscriptionMapper.toEntity(inscriptionDTO);

			// Control the object's fields
			checkFields(inscriptionDTO);
			
			// From template : service-impl-control-non-feign-client-02-template-java.tpl
			// Set mandatory foreign key CandidatEntity
			Long candidatId = inscriptionDTO.getCandidatId();
			CandidatDTO candidatDTO = candidatService.findCandidatById(candidatId);
			if (candidatDTO != null) {
				inscriptionEntity.setCandidatEntity(candidatMapper.toEntity(candidatDTO));
			} else {
				throw new Exception(String.format("Failed to create InscriptionEntity : Candidat with id %d not found !", candidatId));
			}
			
			// Start user code
			
			// End user code

            InscriptionEntity createdInscriptionEntity = inscriptionRepository.save(inscriptionEntity);
            log.info("save() - Inscription with id {} created successfully", createdInscriptionEntity.getId());

			// Start user code
			
			// End user code

            return inscriptionMapper.fromEntity(createdInscriptionEntity);
        }
    }

    @Override
    public InscriptionDTO findInscriptionById(Long id) {
		if (id != null) {
			Optional<InscriptionEntity> optionalInscriptionEntity = inscriptionRepository.findById(id);
			if (optionalInscriptionEntity.isPresent()) {
				return inscriptionMapper.fromEntity(optionalInscriptionEntity.get());
			}
		}
		return null;
    }

    @Override
    public List<InscriptionDTO> findAllInscriptions() {
        List<InscriptionEntity> inscriptionEntityList = inscriptionRepository.findAll();
        List<InscriptionDTO> InscriptionDTOList = inscriptionEntityList
                .stream()
                .map(inscriptionMapper::fromEntity)
                .collect(Collectors.toList());
        log.info("findAll() - {} inscriptionEntityList found", InscriptionDTOList.size());
        return InscriptionDTOList;
    }

    @Override
    public InscriptionDTO updateInscription(InscriptionDTO inscriptionDTO) throws Exception {

		// InscriptionDTO object should not be null
		if (inscriptionDTO == null) {
			throw new Exception("Failed to update Inscription : provided InscriptionDTO is null !");
		} else {
		
			// Control the object's fields
			checkFields(inscriptionDTO);

            Long inscriptionDTOId = inscriptionDTO.getId();
            InscriptionEntity inscriptionEntity = inscriptionRepository.findById(inscriptionDTOId).orElse(null);

            if (inscriptionEntity == null) {
				throw new Exception(String.format("Failed to update Inscription : Inscription with id %d not found !", inscriptionDTOId));
			} else {
				
				// Copy attributes
				inscriptionEntity.setId(inscriptionDTO.getId());
				inscriptionEntity.setDateInscription(inscriptionDTO.getDateInscription());
				inscriptionEntity.setStatut(inscriptionDTO.getStatut());
				inscriptionEntity.setDateSuppression(inscriptionDTO.getDateSuppression());
				//inscriptionEntity.setInscriptionClasseList(inscriptionDTO.getInscriptionClasseList());

				
				// From template : service-impl-control-non-feign-client-02-template-java.tpl
				// Set mandatory foreign key CandidatEntity
				Long candidatId = inscriptionDTO.getCandidatId();
				CandidatDTO candidatDTO = candidatService.findCandidatById(candidatId);
				if (candidatDTO != null) {
					inscriptionEntity.setCandidatEntity(candidatMapper.toEntity(candidatDTO));
				} else {
					throw new Exception(String.format("Failed to update InscriptionEntity : Candidat with id %d not found !", candidatId));
				}

				// Start user code
				
				// End user code
                
                InscriptionEntity updatedInscriptionEntity = inscriptionRepository.save(inscriptionEntity);
                log.info("update() - InscriptionEntity with id {} updated successfully", updatedInscriptionEntity.getId());

				// Start user code
				
				// End user code

                return inscriptionMapper.fromEntity(updatedInscriptionEntity);
            }
        }
    }

    @Override
    public void deleteInscription(Long id) {
        if (id != null) {
            InscriptionEntity inscriptionEntity = inscriptionRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("Inscription with id " + id + " not found"));
            inscriptionRepository.delete(inscriptionEntity);
            log.info("delete() - Inscription with id {} deleted successfully", id);
        } else {
            log.error("delete() - Failed to delete Inscription. Id is null");
        }
    }

    @Override
    public boolean existsById(Long id) {
        return findInscriptionById(id) != null;
    }
	
	@Override
	public void checkFields(InscriptionDTO inscriptionDTO) throws Exception {
	
		// Check all the mandatory fields should be set
		
		// Check Id
		if (inscriptionDTO.getId() == null) {
			throw new Exception("Attribute Id of inscriptionDTO should not be null !");
		}

		// Check DateInscription
		if (inscriptionDTO.getDateInscription() == null) {
			throw new Exception("Attribute DateInscription of inscriptionDTO should not be null !");
		}

		// Check Statut
		if (inscriptionDTO.getStatut() == null) {
			throw new Exception("Attribute Statut of inscriptionDTO should not be null !");
		}

		// Check candidatId
		if (inscriptionDTO.getCandidatId() == null) {
			throw new Exception("Attribute candidatId of inscriptionDTO should not be null !");
		}
		
		// TODO Check all the unique values
	}
}
