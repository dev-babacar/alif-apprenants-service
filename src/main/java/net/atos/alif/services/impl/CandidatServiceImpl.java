package net.atos.alif.services.impl;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.clients.PersonneFeignClient;
import net.atos.alif.clients.dto.PersonneDTO;
import net.atos.alif.clients.enums.Sexe;
import net.atos.alif.dto.CandidatDTO;

import net.atos.alif.entities.CandidatEntity;
import javax.persistence.EntityNotFoundException;

import net.atos.alif.entities.LangueCandidatEntity;
import net.atos.alif.mappers.CandidatMapper;

import net.atos.alif.repository.CandidatRepository;
import net.atos.alif.services.CandidatService;

import org.jetbrains.annotations.NotNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import java.math.BigInteger;
import java.util.*;

/**
 * Service implementation for mapping {@link CandidatService}
 */
@Slf4j
@Service
public class CandidatServiceImpl implements CandidatService {

    @Autowired
    private CandidatRepository candidatRepository;

    @Autowired
    private CandidatMapper candidatMapper;

    @Autowired
    private PersonneFeignClient personneFeignClient;

   /* @Override
    public CandidatDTO createCandidat(CandidatDTO candidatDTO) throws Exception {
        
		// CandidatDTO object should not be null
		if (candidatDTO == null) {
			throw new Exception("Failed to create Candidat : provided CandidatDTO is null !");
		} else {
            CandidatEntity candidatEntity = candidatMapper.toEntity(candidatDTO);

			// Control the object's fields
			checkFields(candidatDTO);
			
			// Start user code

			// End user code

            CandidatEntity createdCandidatEntity = candidatRepository.save(candidatEntity);
            log.info("save() - Candidat with id {} created successfully", createdCandidatEntity.getPersonneId());

			// Start user code
			
			// End user code

            return candidatMapper.fromEntity(createdCandidatEntity);
        }
    }*/

// *********************************************

/*    @Override
    public CandidatDTO createCandidat(CandidatDTO candidatDTO) throws Exception {

        // Vérifier que l'objet CandidatDTO n'est pas nul
        if (candidatDTO == null) {
            throw new Exception("Failed to create Candidat: provided CandidatDTO is null !");
        } else {
            // Mapper le DTO vers une entité Candidat
            CandidatEntity candidatEntity = candidatMapper.toEntity(candidatDTO);

            // Contrôler les champs obligatoires
            checkFields(candidatDTO);

            // Créer ou récupérer la Personne via le Feign Client
            PersonneDTO personneDTO = new PersonneDTO();
            personneDTO.setNom(candidatDTO.getNom());
            personneDTO.setPrenom(candidatDTO.getPrenom());
            personneDTO.setDateNaissance(candidatDTO.getDateNaissance());
            personneDTO.setAdresse(candidatDTO.getAdresse());
            personneDTO.setEmailPrincipal(candidatDTO.getEmailPrincipal());
            personneDTO.setEmailSecondaire(candidatDTO.getEmailSecondaire());
            personneDTO.setTelephonePrincipal(candidatDTO.getTelephonePrincipal());
            personneDTO.setTelephonePrincipal(candidatDTO.getTelephoneSecondaire());
            personneDTO.setNumeroWhatsapp(candidatDTO.getNumeroWhatsapp());
            personneDTO.setSexe(candidatDTO.getSexe());

            //candidatDTO.setPersonne(personneDTO);

            // Appel au service distant pour créer la Personne
            ResponseEntity<PersonneDTO> response = personneFeignClient.createPersonne(personneDTO);
           */
    /* if (response.getStatusCode().is2xxSuccessful()) {
                PersonneDTO createdPersonne = response.getBody();
                candidatEntity.setPersonneId(createdPersonne.getId());
            } else {
                throw new Exception("Failed to create Personne for Candidat!");
            }*/
    /*



            candidatEntity.setPersonneId(response.getBody().getId());

            // Enregistrer le candidat
            CandidatEntity createdCandidatEntity = candidatRepository.save(candidatEntity);
            log.info("save() - Candidat with id {} created successfully", createdCandidatEntity.getPersonneId());

            return candidatMapper.fromEntity(createdCandidatEntity);
        }
    }*/

    @Override
    public CandidatDTO createCandidat(CandidatDTO candidatDTO) throws Exception {
        // Vérifier que l'objet CandidatDTO n'est pas nul
        if (candidatDTO == null) {
            throw new Exception("Failed to create Candidat: provided CandidatDTO is null !");
        }

        // Contrôler les champs obligatoires
        checkFields(candidatDTO);

        // Créer la Personne via le Feign Client
        PersonneDTO personneDTO = new PersonneDTO();
        personneDTO.setNom(candidatDTO.getNom());
        personneDTO.setPrenom(candidatDTO.getPrenom());
        personneDTO.setDateNaissance(candidatDTO.getDateNaissance());
        personneDTO.setAdresse(candidatDTO.getAdresse());
        personneDTO.setEmailPrincipal(candidatDTO.getEmailPrincipal());
        personneDTO.setEmailSecondaire(candidatDTO.getEmailSecondaire());
        personneDTO.setTelephonePrincipal(candidatDTO.getTelephonePrincipal());
        personneDTO.setTelephoneSecondaire(candidatDTO.getTelephoneSecondaire());
        personneDTO.setNumeroWhatsapp(candidatDTO.getNumeroWhatsapp());
        personneDTO.setSexe(candidatDTO.getSexe());

        // Appel au service distant pour créer la Personne
        ResponseEntity<PersonneDTO> response = personneFeignClient.createPersonne(personneDTO);
        log.info("Réponse du Feign Client - Status: {}", response.getStatusCode());
        log.info("Réponse du Feign Client - Body: {}", response.getBody());

        // Vérifier si la création a réussi
        if (response.getStatusCode().is2xxSuccessful()) {
            PersonneDTO createdPersonne = response.getBody();
            Long idPersonne = response.getBody().getId();
            candidatDTO.setPersonneId(Objects.requireNonNull(idPersonne));

            // Mapper le DTO vers une entité Candidat
            CandidatEntity candidatEntity = candidatMapper.toEntity(candidatDTO);
            // Assigner l'ID de la personne créée à l'entité candidat

            // Enregistrer le candidat
            candidatEntity.setPersonneId(idPersonne);
            CandidatEntity createdCandidatEntity = candidatRepository.save(candidatEntity);
            log.info("save() - Candidat with id {} created successfully", createdCandidatEntity.getPersonneId());

            return candidatMapper.fromEntity(createdCandidatEntity);
        } else {
            // Gestion de l'erreur en cas d'échec de la création de la Personne
            throw new Exception("Failed to create Personne for Candidat! Status code: " + response.getStatusCode());
        }
    }


    @Override
    public CandidatDTO findCandidatById(Long id) {
        if (id != null) {
            Optional<CandidatEntity> optionalCandidatEntity = candidatRepository.findById(id);
            if (optionalCandidatEntity.isPresent()) {
                CandidatDTO candidatDTO = candidatMapper.fromEntity(optionalCandidatEntity.get());
                candidatDTO.setPersonne(personneFeignClient.findPersonneById(optionalCandidatEntity.get().getPersonneId()).getBody());
                return candidatDTO;
            }
        }
        return null;
    }


    private CandidatDTO mapCandidatDTOS(Object[] candidat) {
        CandidatDTO candidatDTO = new CandidatDTO();

        try {
            log.info("Mapping Candidat: {}", Arrays.toString(candidat));

            candidatDTO.setPersonneId((Long) candidat[0]); // ID personne
            candidatDTO.setNom((String) candidat[1]); // Nom de la personne
            candidatDTO.setPrenom((String) candidat[2]); // Prénom de la personne
            candidatDTO.setAdresse((String) candidat[3]); // Adresse
            candidatDTO.setEmailPrincipal((String) candidat[4]); // Email principal
            candidatDTO.setTelephonePrincipal((String) candidat[5]); // Téléphone principal
            candidatDTO.setSexe((Sexe) candidat[6]); // Sexe
            candidatDTO.setTelephoneSecondaire((String) candidat[7]); // Téléphone secondaire
        } catch (Exception e) {
            log.error("Error while mapping candidat data: ", e);
        }

        return candidatDTO;
    }




    @Override
    public List<CandidatDTO> findAllCandidats() {
        // From template : service-impl-method-find-all-02.tpl
        List<CandidatEntity> candidatEntityList = candidatRepository.findAll();

        List<CandidatDTO> candidatDTOList = new ArrayList<>();

        // For each CandidatEntity we build CandidatDTO and
        // then update its parent class attributes PersonneDTO
        for (CandidatEntity candidatEntity : candidatEntityList) {

            CandidatDTO candidatDTO = findCandidatById(candidatEntity.getPersonneId());

            // Start user code

            // End user code

            candidatDTOList.add(candidatDTO);
        }

        log.info("findAll() - {} candidatEntityList found", candidatDTOList.size());

        return candidatDTOList;
    }
    @Override
    public CandidatDTO updateCandidat(CandidatDTO candidatDTO) throws Exception {

		// CandidatDTO object should not be null
		if (candidatDTO == null) {
			throw new Exception("Failed to update Candidat : provided CandidatDTO is null !");
		} else {
		
			// Control the object's fields
			checkFields(candidatDTO);

            Long candidatDTOId = candidatDTO.getId();
            CandidatEntity candidatEntity = candidatRepository.findById(candidatDTOId).orElse(null);

            if (candidatEntity == null) {
				throw new Exception(String.format("Failed to update Candidat : Candidat with id %d not found !", candidatDTOId));
			} else {
				
				// Copy attributes
				candidatEntity.setEtablissementFrequente(candidatDTO.getEtablissementFrequente());
				candidatEntity.setDureeEtude(candidatDTO.getDureeEtude());
				candidatEntity.setProfession(candidatDTO.getProfession());
				//candidatEntity.setInscriptionList(candidatDTO.getInscriptionList());
                System.out.println("--------------------------------------------------------------------" );
                System.out.println("Langues envoyées : " + candidatDTO.getLangueCandidatList());
                System.out.println("--------------------------------------------------------------------" );

                List<LangueCandidatEntity> langues = candidatMapper.toEntityList(candidatDTO.getLangueCandidatList());
                for (LangueCandidatEntity langueCandidat : langues) {
                    langueCandidat.setCandidatEntity(candidatEntity);
                }
                candidatEntity.setLangueCandidatList(candidatMapper.toEntityList(candidatDTO.getLangueCandidatList()));
                log.info("LangueCandidatList DTO: {}", candidatDTO.getLangueCandidatList());
                //candidatEntity.setResultatTestList(candidatDTO.getResultatTestList());
				//candidatEntity.setClassePersonnaliseeCandidatList(candidatDTO.getClassePersonnaliseeCandidatList());

				
				// Start user code
				
				// End user code
                CandidatEntity updatedCandidatEntity = candidatRepository.save(candidatEntity);
                log.info("update() - CandidatEntity with id {} updated successfully", updatedCandidatEntity.getPersonneId());

                // Start user code
				
				// End user code

                return candidatMapper.fromEntity(updatedCandidatEntity);
            }
        }
    }

    @Override
    public void deleteCandidat(Long id) {
        if (id != null) {
            CandidatEntity candidatEntity = candidatRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("Candidat with id " + id + " not found"));
            candidatRepository.delete(candidatEntity);
            log.info("delete() - Candidat with id {} deleted successfully", id);
        } else {
            log.error("delete() - Failed to delete Candidat. Id is null");
        }
    }

    @Override
    public boolean existsById(Long id) {
        return findCandidatById(id) != null;
    }
	
	@Override
	public void checkFields(CandidatDTO candidatDTO) throws Exception {
	
		// Check all the mandatory fields should be set
		
		// TODO Check all the unique values
	}

  /* @Override
    public Page<CandidatDTO> findAllCandidatsPageable(Pageable pageable) {
        Page<Object[]> candidats = candidatRepository.findAllCandidats(pageable);
       log.info("Raw data fetched: {}", candidats.getContent());
        return candidats.map(this::mapCandidatDTOS);

    }*/
  @Override
  public Page<CandidatDTO> findAllCandidatsPageable(Pageable pageable) {
      Page<Object[]> candidats = candidatRepository.findAllCandidats(pageable);
      List<CandidatDTO> candidatDTOS = getCandidatDTOS(candidats);

      return new PageImpl<>(candidatDTOS, pageable, candidats.getTotalElements());
  }

   @NotNull
    private List<CandidatDTO> getCandidatDTOS(Page<Object[]> candidats) {
        List<CandidatDTO> candidatDTOS = new ArrayList<>();

        for (Object[] candidat : candidats.getContent()) {
            CandidatDTO candidatDTO = new CandidatDTO();
            //ApprenantDTO apprenantDTO = new ApprenantDTO();
            // Mapper les champs spécifiques

            //apprenantDTO.setMatricule((String) candidat[0]);
            candidatDTO.setPersonneId(Long.valueOf(String.valueOf((BigInteger) candidat[0])));
            candidatDTO.setNom((String) candidat[1]);
            candidatDTO.setPrenom((String) candidat[2]);
            candidatDTO.setAdresse((String) candidat[3]);
            candidatDTO.setEmailPrincipal((String) candidat[4]);
            candidatDTO.setTelephonePrincipal((String) candidat[5]);
            candidatDTO.setSexe(Sexe.valueOf((String) candidat[6]));
            candidatDTO.setTelephoneSecondaire((String) candidat[7]);


            // Ajouter au DTO
            candidatDTOS.add(candidatDTO);
        }

        return candidatDTOS;
    }






}
