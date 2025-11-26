package net.atos.alif.services.impl;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.clients.PersonneFeignClient;
import net.atos.alif.clients.enums.Sexe;
import net.atos.alif.dto.ApprenantDTO;

import net.atos.alif.dto.CandidatDTO;
import net.atos.alif.entities.ApprenantEntity;
import javax.persistence.EntityNotFoundException;

import net.atos.alif.mappers.ApprenantMapper;

import net.atos.alif.repository.ApprenantRepository;
import net.atos.alif.services.ApprenantService;

import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;


/**
 * Service implementation for mapping {@link ApprenantService}
 */
@Slf4j
@Service
public class ApprenantServiceImpl implements ApprenantService {

    @Autowired
    private ApprenantRepository apprenantRepository;

    @Autowired
    private ApprenantMapper apprenantMapper;

    @Autowired
    private PersonneFeignClient personneFeignClient;


    @Override
    public ApprenantDTO createApprenant(ApprenantDTO apprenantDTO) throws Exception {
        
		// ApprenantDTO object should not be null
		if (apprenantDTO == null) {
			throw new Exception("Failed to create Apprenant : provided ApprenantDTO is null !");
		} else {
            ApprenantEntity apprenantEntity = apprenantMapper.toEntity(apprenantDTO);

			// Control the object's fields
			checkFields(apprenantDTO);
			
			// Start user code
			
			// End user code

            ApprenantEntity createdApprenantEntity = apprenantRepository.save(apprenantEntity);
            log.info("save() - Apprenant with id {} created successfully", createdApprenantEntity.getPersonneId());

			// Start user code
			
			// End user code

            return apprenantMapper.fromEntity(createdApprenantEntity);
        }
    }

    @Override
    public ApprenantDTO findApprenantById(Long id) {
		if (id != null) {
			Optional<ApprenantEntity> optionalApprenantEntity = apprenantRepository.findById(id);
			if (optionalApprenantEntity.isPresent()) {
                ApprenantDTO apprenantDTO = apprenantMapper.fromEntity(optionalApprenantEntity.get());
                apprenantDTO.setPersonne(personneFeignClient.findPersonneById(optionalApprenantEntity.get().getPersonneId()).getBody());
				return apprenantDTO;
			}
		}
		return null;
    }

    @Override
    public List<ApprenantDTO> findAllApprenants() {

        // From template : service-impl-method-find-all-02.tpl
        List<ApprenantEntity> apprenantEntityList = apprenantRepository.findAll();

        List<ApprenantDTO> apprenantDTOList = new ArrayList<>();

        // For each CandidatEntity we build CandidatDTO and
        // then update its parent class attributes PersonneDTO
        for (ApprenantEntity apprenantEntity : apprenantEntityList) {

            ApprenantDTO apprenantDTO = findApprenantById(apprenantEntity.getPersonneId());

            // Start user code

            // End user code

            apprenantDTOList.add(apprenantDTO);
        }

        log.info("findAll() - {} apprenantEntityList found", apprenantDTOList.size());

        return apprenantDTOList;

    }

    @Override
    public ApprenantDTO updateApprenant(ApprenantDTO apprenantDTO) throws Exception {

		// ApprenantDTO object should not be null
		if (apprenantDTO == null) {
			throw new Exception("Failed to update Apprenant : provided ApprenantDTO is null !");
		} else {
		
			// Control the object's fields
			checkFields(apprenantDTO);

            Long apprenantDTOId = apprenantDTO.getId();
            ApprenantEntity apprenantEntity = apprenantRepository.findById(apprenantDTOId).orElse(null);

            if (apprenantEntity == null) {
				throw new Exception(String.format("Failed to update Apprenant : Apprenant with id %d not found !", apprenantDTOId));
			} else {
				
				// Copy attributes
				apprenantEntity.setMatricule(apprenantDTO.getMatricule());
				apprenantEntity.setStatut(apprenantDTO.getStatut());

				
				// Start user code
				
				// End user code
                
                ApprenantEntity updatedApprenantEntity = apprenantRepository.save(apprenantEntity);
                log.info("update() - ApprenantEntity with id {} updated successfully", updatedApprenantEntity.getPersonneId());

				// Start user code
				
				// End user code

                return apprenantMapper.fromEntity(updatedApprenantEntity);
            }
        }
    }

    @Override
    public void deleteApprenant(Long id) {
        if (id != null) {
            ApprenantEntity apprenantEntity = apprenantRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("Apprenant with id " + id + " not found"));
            apprenantRepository.delete(apprenantEntity);
            log.info("delete() - Apprenant with id {} deleted successfully", id);
        } else {
            log.error("delete() - Failed to delete Apprenant. Id is null");
        }
    }

    @Override
    public boolean existsById(Long id) {
        return findApprenantById(id) != null;
    }
	
	@Override
	public void checkFields(ApprenantDTO apprenantDTO) throws Exception {
	
		// Check all the mandatory fields should be set
		
		// Check Matricule
		if (apprenantDTO.getMatricule() == null) {
			throw new Exception("Attribute Matricule of apprenantDTO should not be null !");
		}

		// Check Statut
		if (apprenantDTO.getStatut() == null) {
			throw new Exception("Attribute Statut of apprenantDTO should not be null !");
		}
		
		// TODO Check all the unique values
	}
    // Start user code

    @Override
    public ApprenantDTO findApprenantByMatricule(String matricule) {
        return apprenantMapper.fromEntity(apprenantRepository.findByMatriculeIgnoreCase(matricule));
    }

    @Override
    public Page<ApprenantDTO> findAllApprenantsPageable(Pageable pageable) {
        Page<Object[]> apprenants = apprenantRepository.findAllApprenants(pageable);
        List<ApprenantDTO> apprenantDTOS = getApprenantDTOS(apprenants);

        return new PageImpl<>(apprenantDTOS, pageable, apprenants.getTotalElements());
    }

    @NotNull
    private List<ApprenantDTO> getApprenantDTOS(Page<Object[]> apprenants) {
        List<ApprenantDTO> apprenantDTOS = new ArrayList<>();

        for (Object[] apprenant : apprenants.getContent()) {
            ApprenantDTO apprenantDTO = new ApprenantDTO();
            //ApprenantDTO apprenantDTO = new ApprenantDTO();
            // Mapper les champs spécifiques

            apprenantDTO.setMatricule((String) apprenant[0]);
            //apprenantDTO.setPersonneId(Long.valueOf(String.valueOf((String) apprenant[1])));

            apprenantDTO.setNom((String) apprenant[1]);
            apprenantDTO.setPrenom((String) apprenant[2]);
            apprenantDTO.setAdresse((String) apprenant[3]);
            apprenantDTO.setEmailPrincipal((String) apprenant[4]);
            apprenantDTO.setTelephonePrincipal((String) apprenant[5]);
            apprenantDTO.setSexe(Sexe.valueOf((String) apprenant[6]));
            apprenantDTO.setTelephoneSecondaire((String) apprenant[7]);


            // Ajouter au DTO
            apprenantDTOS.add(apprenantDTO);
        }

        return apprenantDTOS;
    }

    // End user code

}
