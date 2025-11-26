package net.atos.alif.services.impl;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.dto.RemiseDTO;
import net.atos.alif.clients.dto.CompteUtilisateurDTO;
import net.atos.alif.dto.InscriptionClasseDTO;
import net.atos.alif.entities.RemiseEntity;
import javax.persistence.EntityNotFoundException;
import net.atos.alif.mappers.RemiseMapper;
import net.atos.alif.mappers.InscriptionClasseMapper;
import net.atos.alif.repository.RemiseRepository;
import net.atos.alif.services.RemiseService;
import net.atos.alif.services.InscriptionClasseService;
import net.atos.alif.clients.CompteUtilisateurFeignClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for mapping {@link RemiseService}
 */
@Slf4j
@Service
public class RemiseServiceImpl implements RemiseService {

    @Autowired
    private RemiseRepository remiseRepository;

    @Autowired
    private RemiseMapper remiseMapper;

    @Autowired
	private InscriptionClasseMapper inscriptionClasseMapper;

    @Autowired
	private InscriptionClasseService inscriptionClasseService;
	
	@Autowired
	private CompteUtilisateurFeignClient compteUtilisateurFeignClient;

    @Override
    public RemiseDTO createRemise(RemiseDTO remiseDTO) throws Exception {
        
		// RemiseDTO object should not be null
		if (remiseDTO == null) {
			throw new Exception("Failed to create Remise : provided RemiseDTO is null !");
		} else {
            RemiseEntity remiseEntity = remiseMapper.toEntity(remiseDTO);

			// Control the object's fields
			checkFields(remiseDTO);
			
			// From template : service-impl-control-feign-client-02-template-java.tpl
			// Set mandatory foreign key CompteUtilisateurEntity
			CompteUtilisateurDTO compteUtilisateurDTODemandeur = null;
			if (compteUtilisateurFeignClient != null) {
				Long compteUtilisateurDemandeurId = remiseDTO.getCompteUtilisateurDemandeurId();
				compteUtilisateurDTODemandeur = compteUtilisateurFeignClient.findCompteUtilisateurById(compteUtilisateurDemandeurId).getBody();
				if (compteUtilisateurDTODemandeur != null) {
					remiseEntity.setCompteUtilisateurDemandeurId(compteUtilisateurDemandeurId);
				} else {
					throw new Exception(String.format("Failed to create RemiseEntity : CompteUtilisateur with id %d not found !", compteUtilisateurDemandeurId));
				}
			} else {
				throw new Exception(String.format("Failed to create RemiseEntity : CompteUtilisateur feign client not loaded !"));
			}

			// From template : service-impl-control-feign-client-01-template-java.tpl
			// Set optional foreign key CompteUtilisateurEntity
			CompteUtilisateurDTO compteUtilisateurDTOValidateur = null;
			if (compteUtilisateurFeignClient != null) {
				Long compteUtilisateurValidateurId = remiseDTO.getCompteUtilisateurValidateurId();
				compteUtilisateurDTOValidateur = compteUtilisateurFeignClient.findCompteUtilisateurById(compteUtilisateurValidateurId).getBody();
				if (compteUtilisateurDTOValidateur != null) {
					remiseEntity.setCompteUtilisateurValidateurId(compteUtilisateurValidateurId);
				}
			}

			// From template : service-impl-control-non-feign-client-02-template-java.tpl
			// Set mandatory foreign key InscriptionClasseEntity
			Long inscriptionClasseId = remiseDTO.getInscriptionClasseId();
			InscriptionClasseDTO inscriptionClasseDTO = inscriptionClasseService.findInscriptionClasseById(inscriptionClasseId);
			if (inscriptionClasseDTO != null) {
				remiseEntity.setInscriptionClasseEntity(inscriptionClasseMapper.toEntity(inscriptionClasseDTO));
			} else {
				throw new Exception(String.format("Failed to create RemiseEntity : InscriptionClasse with id %d not found !", inscriptionClasseId));
			}
			
			// Start user code
			
			// End user code

            RemiseEntity createdRemiseEntity = remiseRepository.save(remiseEntity);
            log.info("save() - Remise with id {} created successfully", createdRemiseEntity.getId());

			// Start user code
			
			// End user code

            return remiseMapper.fromEntity(createdRemiseEntity);
        }
    }

    @Override
    public RemiseDTO findRemiseById(Long id) {
		if (id != null) {
			Optional<RemiseEntity> optionalRemiseEntity = remiseRepository.findById(id);
			if (optionalRemiseEntity.isPresent()) {
				return remiseMapper.fromEntity(optionalRemiseEntity.get());
			}
		}
		return null;
    }

    @Override
    public List<RemiseDTO> findAllRemises() {
        List<RemiseEntity> remiseEntityList = remiseRepository.findAll();
        List<RemiseDTO> RemiseDTOList = remiseEntityList
                .stream()
                .map(remiseMapper::fromEntity)
                .collect(Collectors.toList());
        log.info("findAll() - {} remiseEntityList found", RemiseDTOList.size());
        return RemiseDTOList;
    }

    @Override
    public RemiseDTO updateRemise(RemiseDTO remiseDTO) throws Exception {

		// RemiseDTO object should not be null
		if (remiseDTO == null) {
			throw new Exception("Failed to update Remise : provided RemiseDTO is null !");
		} else {
		
			// Control the object's fields
			checkFields(remiseDTO);

            Long remiseDTOId = remiseDTO.getId();
            RemiseEntity remiseEntity = remiseRepository.findById(remiseDTOId).orElse(null);

            if (remiseEntity == null) {
				throw new Exception(String.format("Failed to update Remise : Remise with id %d not found !", remiseDTOId));
			} else {
				
				// Copy attributes
				remiseEntity.setId(remiseDTO.getId());
				remiseEntity.setNatureRemise(remiseDTO.getNatureRemise());
				remiseEntity.setPourcentage(remiseDTO.getPourcentage());
				remiseEntity.setStatutRemise(remiseDTO.getStatutRemise());
				remiseEntity.setDateSoumission(remiseDTO.getDateSoumission());
				remiseEntity.setDateValidation(remiseDTO.getDateValidation());
				remiseEntity.setRetroactivite(remiseDTO.isRetroactivite());
				remiseEntity.setCommentaires(remiseDTO.getCommentaires());
				remiseEntity.setDateApplication(remiseDTO.getDateApplication());
				remiseEntity.setDateSuppression(remiseDTO.getDateSuppression());

				
				// From template : service-impl-control-feign-client-02-template-java.tpl
				// Set mandatory foreign key CompteUtilisateurEntity
				CompteUtilisateurDTO compteUtilisateurDTODemandeur = null;
				if (compteUtilisateurFeignClient != null) {
					Long compteUtilisateurDemandeurId = remiseDTO.getCompteUtilisateurDemandeurId();
					compteUtilisateurDTODemandeur = compteUtilisateurFeignClient.findCompteUtilisateurById(compteUtilisateurDemandeurId).getBody();
					if (compteUtilisateurDTODemandeur != null) {
						remiseEntity.setCompteUtilisateurDemandeurId(compteUtilisateurDemandeurId);
					} else {
						throw new Exception(String.format("Failed to update RemiseEntity : CompteUtilisateur with id %d not found !", compteUtilisateurDemandeurId));
					}
				} else {
					throw new Exception(String.format("Failed to update RemiseEntity : CompteUtilisateur feign client not loaded !"));
				}

				// From template : service-impl-control-feign-client-01-template-java.tpl
				// Set optional foreign key CompteUtilisateurEntity
				CompteUtilisateurDTO compteUtilisateurDTOValidateur = null;
				if (compteUtilisateurFeignClient != null) {
					Long compteUtilisateurValidateurId = remiseDTO.getCompteUtilisateurValidateurId();
					compteUtilisateurDTOValidateur = compteUtilisateurFeignClient.findCompteUtilisateurById(compteUtilisateurValidateurId).getBody();
					if (compteUtilisateurDTOValidateur != null) {
						remiseEntity.setCompteUtilisateurValidateurId(compteUtilisateurValidateurId);
					}
				}

				// From template : service-impl-control-non-feign-client-02-template-java.tpl
				// Set mandatory foreign key InscriptionClasseEntity
				Long inscriptionClasseId = remiseDTO.getInscriptionClasseId();
				InscriptionClasseDTO inscriptionClasseDTO = inscriptionClasseService.findInscriptionClasseById(inscriptionClasseId);
				if (inscriptionClasseDTO != null) {
					remiseEntity.setInscriptionClasseEntity(inscriptionClasseMapper.toEntity(inscriptionClasseDTO));
				} else {
					throw new Exception(String.format("Failed to update RemiseEntity : InscriptionClasse with id %d not found !", inscriptionClasseId));
				}

				// Start user code
				
				// End user code
                
                RemiseEntity updatedRemiseEntity = remiseRepository.save(remiseEntity);
                log.info("update() - RemiseEntity with id {} updated successfully", updatedRemiseEntity.getId());

				// Start user code
				
				// End user code

                return remiseMapper.fromEntity(updatedRemiseEntity);
            }
        }
    }

    @Override
    public void deleteRemise(Long id) {
        if (id != null) {
            RemiseEntity remiseEntity = remiseRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("Remise with id " + id + " not found"));
            remiseRepository.delete(remiseEntity);
            log.info("delete() - Remise with id {} deleted successfully", id);
        } else {
            log.error("delete() - Failed to delete Remise. Id is null");
        }
    }

    @Override
    public boolean existsById(Long id) {
        return findRemiseById(id) != null;
    }
	
	@Override
	public void checkFields(RemiseDTO remiseDTO) throws Exception {
	
		// Check all the mandatory fields should be set
		
		// Check Id
		if (remiseDTO.getId() == null) {
			throw new Exception("Attribute Id of remiseDTO should not be null !");
		}

		// Check NatureRemise
		if (remiseDTO.getNatureRemise() == null) {
			throw new Exception("Attribute NatureRemise of remiseDTO should not be null !");
		}

		// Check Pourcentage
		if (remiseDTO.getPourcentage() == null) {
			throw new Exception("Attribute Pourcentage of remiseDTO should not be null !");
		}

		// Check StatutRemise
		if (remiseDTO.getStatutRemise() == null) {
			throw new Exception("Attribute StatutRemise of remiseDTO should not be null !");
		}

		// Check DateSoumission
		if (remiseDTO.getDateSoumission() == null) {
			throw new Exception("Attribute DateSoumission of remiseDTO should not be null !");
		}

		// Check compteUtilisateurDemandeurId
		if (remiseDTO.getCompteUtilisateurDemandeurId() == null) {
			throw new Exception("Attribute compteUtilisateurDemandeurId of remiseDTO should not be null !");
		}

		// Check inscriptionClasseId
		if (remiseDTO.getInscriptionClasseId() == null) {
			throw new Exception("Attribute inscriptionClasseId of remiseDTO should not be null !");
		}
		
		// TODO Check all the unique values
	}
}
