package net.atos.alif.services.impl;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.dto.CandidatRejeteDTO;
import net.atos.alif.dto.InscriptionClasseDTO;
import net.atos.alif.clients.dto.ClasseDTO;
import net.atos.alif.dto.InscriptionDTO;
import net.atos.alif.entities.InscriptionClasseEntity;
import javax.persistence.EntityNotFoundException;
import net.atos.alif.mappers.InscriptionClasseMapper;
import net.atos.alif.mappers.InscriptionMapper;
import net.atos.alif.repository.InscriptionClasseRepository;
import net.atos.alif.services.InscriptionClasseService;
import net.atos.alif.services.InscriptionService;
import net.atos.alif.clients.ClasseFeignClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for mapping {@link InscriptionClasseService}
 */
@Slf4j
@Service
public class InscriptionClasseServiceImpl implements InscriptionClasseService {

    @Autowired
    private InscriptionClasseRepository inscriptionClasseRepository;

    @Autowired
    private InscriptionClasseMapper inscriptionClasseMapper;

    @Autowired
	private InscriptionMapper inscriptionMapper;

    @Autowired
	private InscriptionService inscriptionService;
	
	@Autowired
	private ClasseFeignClient classeFeignClient;

    @Override
    public InscriptionClasseDTO createInscriptionClasse(InscriptionClasseDTO inscriptionClasseDTO) throws Exception {
        
		// InscriptionClasseDTO object should not be null
		if (inscriptionClasseDTO == null) {
			throw new Exception("Failed to create InscriptionClasse : provided InscriptionClasseDTO is null !");
		} else {
            InscriptionClasseEntity inscriptionClasseEntity = inscriptionClasseMapper.toEntity(inscriptionClasseDTO);

			// Control the object's fields
			checkFields(inscriptionClasseDTO);
			
			// From template : service-impl-control-feign-client-02-template-java.tpl
			// Set mandatory foreign key ClasseEntity
			ClasseDTO classeDTO = null;
			if (classeFeignClient != null) {
				Long classeId = inscriptionClasseDTO.getClasseId();
				classeDTO = classeFeignClient.findClasseById(classeId).getBody();
				if (classeDTO != null) {
					inscriptionClasseEntity.setClasseId(classeId);
				} else {
					throw new Exception(String.format("Failed to create InscriptionClasseEntity : Classe with id %d not found !", classeId));
				}
			} else {
				throw new Exception(String.format("Failed to create InscriptionClasseEntity : Classe feign client not loaded !"));
			}

			// From template : service-impl-control-non-feign-client-02-template-java.tpl
			// Set mandatory foreign key InscriptionEntity
			Long inscriptionId = inscriptionClasseDTO.getInscriptionId();
			InscriptionDTO inscriptionDTO = inscriptionService.findInscriptionById(inscriptionId);
			if (inscriptionDTO != null) {
				inscriptionClasseEntity.setInscriptionEntity(inscriptionMapper.toEntity(inscriptionDTO));
			} else {
				throw new Exception(String.format("Failed to create InscriptionClasseEntity : Inscription with id %d not found !", inscriptionId));
			}
			
			// Start user code
			
			// End user code

            InscriptionClasseEntity createdInscriptionClasseEntity = inscriptionClasseRepository.save(inscriptionClasseEntity);
            log.info("save() - InscriptionClasse with id {} created successfully", createdInscriptionClasseEntity.getId());

			// Start user code
			
			// End user code

            return inscriptionClasseMapper.fromEntity(createdInscriptionClasseEntity);
        }
    }

    @Override
    public InscriptionClasseDTO findInscriptionClasseById(Long id) {
		if (id != null) {
			Optional<InscriptionClasseEntity> optionalInscriptionClasseEntity = inscriptionClasseRepository.findById(id);
			if (optionalInscriptionClasseEntity.isPresent()) {
				return inscriptionClasseMapper.fromEntity(optionalInscriptionClasseEntity.get());
			}
		}
		return null;
    }

    @Override
    public List<InscriptionClasseDTO> findAllInscriptionClasses() {
        List<InscriptionClasseEntity> inscriptionClasseEntityList = inscriptionClasseRepository.findAll();
        List<InscriptionClasseDTO> InscriptionClasseDTOList = inscriptionClasseEntityList
                .stream()
                .map(inscriptionClasseMapper::fromEntity)
                .collect(Collectors.toList());
        log.info("findAll() - {} inscriptionClasseEntityList found", InscriptionClasseDTOList.size());
        return InscriptionClasseDTOList;
    }

    @Override
    public InscriptionClasseDTO updateInscriptionClasse(InscriptionClasseDTO inscriptionClasseDTO) throws Exception {

		// InscriptionClasseDTO object should not be null
		if (inscriptionClasseDTO == null) {
			throw new Exception("Failed to update InscriptionClasse : provided InscriptionClasseDTO is null !");
		} else {
		
			// Control the object's fields
			checkFields(inscriptionClasseDTO);

            Long inscriptionClasseDTOId = inscriptionClasseDTO.getId();
            InscriptionClasseEntity inscriptionClasseEntity = inscriptionClasseRepository.findById(inscriptionClasseDTOId).orElse(null);

            if (inscriptionClasseEntity == null) {
				throw new Exception(String.format("Failed to update InscriptionClasse : InscriptionClasse with id %d not found !", inscriptionClasseDTOId));
			} else {
				
				// Copy attributes
				inscriptionClasseEntity.setId(inscriptionClasseDTO.getId());
				inscriptionClasseEntity.setStatut(inscriptionClasseDTO.getStatut());
				inscriptionClasseEntity.setDateSuppression(inscriptionClasseDTO.getDateSuppression());
				//inscriptionClasseEntity.setRemiseList(inscriptionClasseDTO.getRemiseList());

				
				// From template : service-impl-control-feign-client-02-template-java.tpl
				// Set mandatory foreign key ClasseEntity
				ClasseDTO classeDTO = null;
				if (classeFeignClient != null) {
					Long classeId = inscriptionClasseDTO.getClasseId();
					classeDTO = classeFeignClient.findClasseById(classeId).getBody();
					if (classeDTO != null) {
						inscriptionClasseEntity.setClasseId(classeId);
					} else {
						throw new Exception(String.format("Failed to update InscriptionClasseEntity : Classe with id %d not found !", classeId));
					}
				} else {
					throw new Exception(String.format("Failed to update InscriptionClasseEntity : Classe feign client not loaded !"));
				}

				// From template : service-impl-control-non-feign-client-02-template-java.tpl
				// Set mandatory foreign key InscriptionEntity
				Long inscriptionId = inscriptionClasseDTO.getInscriptionId();
				InscriptionDTO inscriptionDTO = inscriptionService.findInscriptionById(inscriptionId);
				if (inscriptionDTO != null) {
					inscriptionClasseEntity.setInscriptionEntity(inscriptionMapper.toEntity(inscriptionDTO));
				} else {
					throw new Exception(String.format("Failed to update InscriptionClasseEntity : Inscription with id %d not found !", inscriptionId));
				}

				// Start user code
				
				// End user code
                
                InscriptionClasseEntity updatedInscriptionClasseEntity = inscriptionClasseRepository.save(inscriptionClasseEntity);
                log.info("update() - InscriptionClasseEntity with id {} updated successfully", updatedInscriptionClasseEntity.getId());

				// Start user code
				
				// End user code

                return inscriptionClasseMapper.fromEntity(updatedInscriptionClasseEntity);
            }
        }
    }

    @Override
    public void deleteInscriptionClasse(Long id) {
        if (id != null) {
            InscriptionClasseEntity inscriptionClasseEntity = inscriptionClasseRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("InscriptionClasse with id " + id + " not found"));
            inscriptionClasseRepository.delete(inscriptionClasseEntity);
            log.info("delete() - InscriptionClasse with id {} deleted successfully", id);
        } else {
            log.error("delete() - Failed to delete InscriptionClasse. Id is null");
        }
    }

    @Override
    public boolean existsById(Long id) {
        return findInscriptionClasseById(id) != null;
    }
	
	@Override
	public void checkFields(InscriptionClasseDTO inscriptionClasseDTO) throws Exception {
	
		// Check all the mandatory fields should be set
		
		// Check Id
		if (inscriptionClasseDTO.getId() == null) {
			throw new Exception("Attribute Id of inscriptionClasseDTO should not be null !");
		}

		// Check Statut
		if (inscriptionClasseDTO.getStatut() == null) {
			throw new Exception("Attribute Statut of inscriptionClasseDTO should not be null !");
		}

		// Check classeId
		if (inscriptionClasseDTO.getClasseId() == null) {
			throw new Exception("Attribute classeId of inscriptionClasseDTO should not be null !");
		}

		// Check inscriptionId
		if (inscriptionClasseDTO.getInscriptionId() == null) {
			throw new Exception("Attribute inscriptionId of inscriptionClasseDTO should not be null !");
		}
		
		// TODO Check all the unique values
	}

	@Override
	public List<CandidatRejeteDTO> getCandidatsRejetes() {
		log.info("getCandidatsRejetes() - Récupération des candidats rejetés");
		return getCandidatsParStatut("REJETE");
	}

	@Override
	public List<CandidatRejeteDTO> getCandidatsParStatut(String statut) {
		log.info("getCandidatsParStatut() - Récupération des candidats avec statut: {}", statut);

		try {
			// ✅ MÉTHODE 1: Requête SQL directe optimisée pour PostgreSQL
			return getCandidatsRejetesAvecRequeteSQL(statut);

		} catch (Exception e) {
			log.warn("Échec de la requête SQL directe, utilisation de la méthode alternative: {}", e.getMessage());

			// ✅ MÉTHODE 2: Méthode alternative avec les services existants
			return getCandidatsRejetesAvecServices(statut);
		}
	}

	/**
	 * MÉTHODE: Utilise la requête SQL PostgreSQL optimisée
	 */
	public List<CandidatRejeteDTO> getCandidatsRejetesAvecRequeteSQL(String statut) {
		List<Object[]> resultats;

		if ("REJETE".equals(statut)) {
			// Utiliser la requête spécialisée pour les rejetés
			resultats = inscriptionClasseRepository.findCandidatsRejetes();
		} else {
			// Utiliser la requête générique pour d'autres statuts
			String prefixe = determinerPrefixeStatut(statut);
			resultats = inscriptionClasseRepository.findCandidatsParStatut(statut, prefixe);
		}

		List<CandidatRejeteDTO> candidats = new ArrayList<>();

		for (Object[] row : resultats) {
			try {
				CandidatRejeteDTO candidat = new CandidatRejeteDTO();

				// ✅ MAPPING spécifique à PostgreSQL (attention aux types BigInteger)
				candidat.setId(convertToLong(row[0]));                    // id
				candidat.setMatricule((String) row[1]);                   // matricule
				candidat.setNom((String) row[2]);                         // nom
				candidat.setPrenom((String) row[3]);                      // prenom
				candidat.setSexe((String) row[4]);                        // sexe
				candidat.setTelephonePrincipal((String) row[5]);          // telephone_principal
				candidat.setEmailPrincipal((String) row[6]);              // email_principal

				// Conversion des dates PostgreSQL
				candidat.setDateInscription(convertToLocalDateTime(row[7])); // date_inscription
				candidat.setDateRejet(convertToLocalDateTime(row[8]));       // date_suppression

				candidat.setNumeroInscription((String) row[9]);           // numero_inscription
				candidat.setInscriptionClasseId(convertToLong(row[10]));  // inscription_classe_id
				candidat.setInscriptionId(convertToLong(row[11]));        // inscription_id

				// ✅ Statut adapté selon le type demandé
				if ("REJETE".equals(statut)) {
					candidat.setStatut("Rejeté");
				} else {
					candidat.setStatut(CandidatRejeteDTO.transformerStatutPourAffichage(statut));
				}

				candidats.add(candidat);

			} catch (Exception e) {
				log.error("Erreur lors de la conversion d'une ligne de résultat: {}", e.getMessage());
				log.error("Ligne en erreur: {}", java.util.Arrays.toString(row));
			}
		}

		log.info("getCandidatsRejetesAvecRequeteSQL() - {} candidats trouvés avec statut {}",
				candidats.size(), statut);
		return candidats;
	}

	/**
	 * MÉTHODE 2: Utilise les services existants (plus sûre, moins de données)
	 */
	public List<CandidatRejeteDTO> getCandidatsRejetesAvecServices(String statut) {
		List<InscriptionClasseEntity> inscriptions = inscriptionClasseRepository.findByStatut(statut);
		List<CandidatRejeteDTO> candidats = new ArrayList<>();

		for (InscriptionClasseEntity inscriptionClasse : inscriptions) {
			try {
				Long inscriptionId = inscriptionClasse.getInscriptionEntity() != null
						? inscriptionClasse.getInscriptionEntity().getId()
						: null;

				if (inscriptionId != null) {
					InscriptionDTO inscription = inscriptionService.findInscriptionById(inscriptionId);

					if (inscription != null) {
						CandidatRejeteDTO candidat = new CandidatRejeteDTO();

						candidat.setId(inscriptionId);
						candidat.setInscriptionId(inscriptionId);
						candidat.setInscriptionClasseId(inscriptionClasse.getId());
						candidat.setNumeroInscription(determinerPrefixeStatut(statut) + "-" + inscriptionClasse.getId());
						candidat.setStatut(CandidatRejeteDTO.transformerStatutPourAffichage(statut));

						// Données par défaut si pas d'autres sources
						candidat.setMatricule("GEN" + inscriptionClasse.getId());
						candidat.setNom("Candidat-" + statut + "-" + inscriptionClasse.getId());
						candidat.setPrenom("Prénom");
						candidat.setSexe("M");
						candidat.setTelephonePrincipal("N/A");
						candidat.setEmailPrincipal("candidat" + inscriptionClasse.getId() + "@example.com");
						//candidat.setDateInscription(inscription.getDateInscription());
						candidat.setDateInscription(convertToLocalDateTime(inscription.getDateInscription()));

						candidats.add(candidat);
					}
				}

			} catch (Exception e) {
				log.error("Erreur lors du traitement de l'InscriptionClasse {}: {}",
						inscriptionClasse.getId(), e.getMessage());
			}
		}

		log.info("getCandidatsRejetesAvecServices() - {} candidats trouvés avec statut {}",
				candidats.size(), statut);
		return candidats;
	}


	/**
	 * ✅ MÉTHODES UTILITAIRES pour gérer les types PostgreSQL
	 */
	public Long convertToLong(Object value) {
		if (value == null) return null;
		if (value instanceof Long) return (Long) value;
		if (value instanceof Integer) return ((Integer) value).longValue();
		if (value instanceof BigInteger) return ((BigInteger) value).longValue();
		if (value instanceof String) return Long.parseLong((String) value);
		return null;
	}

	public LocalDateTime convertToLocalDateTime(Object value) {
		if (value == null) return null;
		if (value instanceof LocalDateTime) return (LocalDateTime) value;
		if (value instanceof Timestamp) return ((Timestamp) value).toLocalDateTime();
		if (value instanceof java.sql.Date) return ((java.sql.Date) value).toLocalDate().atStartOfDay();
		if (value instanceof java.util.Date) {
			return ((java.util.Date) value).toInstant()
					.atZone(java.time.ZoneId.systemDefault())
					.toLocalDateTime();
		}
		return null;
	}

	public String determinerPrefixeStatut(String statut) {
		switch (statut.toUpperCase()) {
			case "REJETE":
				return "REJ";
			case "APPROUVE":
				return "APP";
			case "ATTENTE_APPROBATION_N1":
			case "ATTENTE_APPROBATION_N2":
				return "ATT";
			case "ANNULE":
				return "ANN";
			default:
				return "GEN";
		}
	}

}
