package net.atos.alif.services.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import net.atos.alif.dto.ClassePersonnaliseeCandidatDTO;
import net.atos.alif.dto.ClassePersonnaliseeDTO;
import net.atos.alif.dto.CandidatDTO;
import net.atos.alif.entities.ClassePersonnaliseeCandidatEntity;
import javax.persistence.EntityNotFoundException;
import net.atos.alif.mappers.ClassePersonnaliseeCandidatMapper;
import net.atos.alif.mappers.ClassePersonnaliseeMapper;
import net.atos.alif.mappers.CandidatMapper;
import net.atos.alif.repository.ClassePersonnaliseeCandidatRepository;
import net.atos.alif.services.ClassePersonnaliseeCandidatService;
import net.atos.alif.services.ClassePersonnaliseeService;
import net.atos.alif.services.CandidatService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for mapping {@link ClassePersonnaliseeCandidatService}
 */
@Slf4j
@RequiredArgsConstructor
@Service
public class ClassePersonnaliseeCandidatServiceImpl implements ClassePersonnaliseeCandidatService {

    @Autowired
    private ClassePersonnaliseeCandidatRepository classePersonnaliseeCandidatRepository;

    @Autowired
    private ClassePersonnaliseeCandidatMapper classePersonnaliseeCandidatMapper;

    @Autowired
	private ClassePersonnaliseeMapper classePersonnaliseeMapper;

	@Autowired
	private CandidatMapper candidatMapper;

    @Autowired
	private ClassePersonnaliseeService classePersonnaliseeService;

	@Autowired
	private CandidatService candidatService;


	private final ClassePersonnaliseeCandidatRepository repository;
	private final ClassePersonnaliseeCandidatMapper mapper;
	
    @Override
    public ClassePersonnaliseeCandidatDTO createClassePersonnaliseeCandidat(ClassePersonnaliseeCandidatDTO classePersonnaliseeCandidatDTO) throws Exception {
        
		// ClassePersonnaliseeCandidatDTO object should not be null
		if (classePersonnaliseeCandidatDTO == null) {
			throw new Exception("Failed to create ClassePersonnaliseeCandidat : provided ClassePersonnaliseeCandidatDTO is null !");
		} else {
            ClassePersonnaliseeCandidatEntity classePersonnaliseeCandidatEntity = classePersonnaliseeCandidatMapper.toEntity(classePersonnaliseeCandidatDTO);

			// Control the object's fields
			checkFields(classePersonnaliseeCandidatDTO);
			
			// From template : service-impl-control-non-feign-client-02-template-java.tpl
			// Set mandatory foreign key ClassePersonnaliseeEntity
			Long classePersonnaliseeId = classePersonnaliseeCandidatDTO.getClassePersonnaliseeId();
			ClassePersonnaliseeDTO classePersonnaliseeDTO = classePersonnaliseeService.findClassePersonnaliseeById(classePersonnaliseeId);
			if (classePersonnaliseeDTO != null) {
				classePersonnaliseeCandidatEntity.setClassePersonnaliseeEntity(classePersonnaliseeMapper.toEntity(classePersonnaliseeDTO));
			} else {
				throw new Exception(String.format("Failed to create ClassePersonnaliseeCandidatEntity : ClassePersonnalisee with id %d not found !", classePersonnaliseeId));
			}

			// From template : service-impl-control-non-feign-client-02-template-java.tpl
			// Set mandatory foreign key CandidatEntity
			Long candidatId = classePersonnaliseeCandidatDTO.getCandidatId();
			CandidatDTO candidatDTO = candidatService.findCandidatById(candidatId);
			if (candidatDTO != null) {
				classePersonnaliseeCandidatEntity.setCandidatEntity(candidatMapper.toEntity(candidatDTO));
			} else {
				throw new Exception(String.format("Failed to create ClassePersonnaliseeCandidatEntity : Candidat with id %d not found !", candidatId));
			}
			
			// Start user code
			
			// End user code

            ClassePersonnaliseeCandidatEntity createdClassePersonnaliseeCandidatEntity = classePersonnaliseeCandidatRepository.save(classePersonnaliseeCandidatEntity);
            log.info("save() - ClassePersonnaliseeCandidat with id {} created successfully", createdClassePersonnaliseeCandidatEntity.getId());

			// Start user code
			
			// End user code

            return classePersonnaliseeCandidatMapper.fromEntity(createdClassePersonnaliseeCandidatEntity);
        }
    }

    @Override
    public ClassePersonnaliseeCandidatDTO findClassePersonnaliseeCandidatById(Long id) {
		if (id != null) {
			Optional<ClassePersonnaliseeCandidatEntity> optionalClassePersonnaliseeCandidatEntity = classePersonnaliseeCandidatRepository.findById(id);
			if (optionalClassePersonnaliseeCandidatEntity.isPresent()) {
				return classePersonnaliseeCandidatMapper.fromEntity(optionalClassePersonnaliseeCandidatEntity.get());
			}
		}
		return null;
    }

    @Override
    public List<ClassePersonnaliseeCandidatDTO> findAllClassePersonnaliseeCandidats() {
        List<ClassePersonnaliseeCandidatEntity> classePersonnaliseeCandidatEntityList = classePersonnaliseeCandidatRepository.findAll();
        List<ClassePersonnaliseeCandidatDTO> ClassePersonnaliseeCandidatDTOList = classePersonnaliseeCandidatEntityList
                .stream()
                .map(classePersonnaliseeCandidatMapper::fromEntity)
                .collect(Collectors.toList());
        log.info("findAll() - {} classePersonnaliseeCandidatEntityList found", ClassePersonnaliseeCandidatDTOList.size());
        return ClassePersonnaliseeCandidatDTOList;
    }

    @Override
    public ClassePersonnaliseeCandidatDTO updateClassePersonnaliseeCandidat(ClassePersonnaliseeCandidatDTO classePersonnaliseeCandidatDTO) throws Exception {

		// ClassePersonnaliseeCandidatDTO object should not be null
		if (classePersonnaliseeCandidatDTO == null) {
			throw new Exception("Failed to update ClassePersonnaliseeCandidat : provided ClassePersonnaliseeCandidatDTO is null !");
		} else {
		
			// Control the object's fields
			checkFields(classePersonnaliseeCandidatDTO);

            Long classePersonnaliseeCandidatDTOId = classePersonnaliseeCandidatDTO.getId();
            ClassePersonnaliseeCandidatEntity classePersonnaliseeCandidatEntity = classePersonnaliseeCandidatRepository.findById(classePersonnaliseeCandidatDTOId).orElse(null);

            if (classePersonnaliseeCandidatEntity == null) {
				throw new Exception(String.format("Failed to update ClassePersonnaliseeCandidat : ClassePersonnaliseeCandidat with id %d not found !", classePersonnaliseeCandidatDTOId));
			} else {
				
				// Copy attributes
				classePersonnaliseeCandidatEntity.setId(classePersonnaliseeCandidatDTO.getId());
				classePersonnaliseeCandidatEntity.setDateSuppression(classePersonnaliseeCandidatDTO.getDateSuppression());

				
				// From template : service-impl-control-non-feign-client-02-template-java.tpl
				// Set mandatory foreign key ClassePersonnaliseeEntity
				Long classePersonnaliseeId = classePersonnaliseeCandidatDTO.getClassePersonnaliseeId();
				ClassePersonnaliseeDTO classePersonnaliseeDTO = classePersonnaliseeService.findClassePersonnaliseeById(classePersonnaliseeId);
				if (classePersonnaliseeDTO != null) {
					classePersonnaliseeCandidatEntity.setClassePersonnaliseeEntity(classePersonnaliseeMapper.toEntity(classePersonnaliseeDTO));
				} else {
					throw new Exception(String.format("Failed to update ClassePersonnaliseeCandidatEntity : ClassePersonnalisee with id %d not found !", classePersonnaliseeId));
				}

				// From template : service-impl-control-non-feign-client-02-template-java.tpl
				// Set mandatory foreign key CandidatEntity
				Long candidatId = classePersonnaliseeCandidatDTO.getCandidatId();
				CandidatDTO candidatDTO = candidatService.findCandidatById(candidatId);
				if (candidatDTO != null) {
					classePersonnaliseeCandidatEntity.setCandidatEntity(candidatMapper.toEntity(candidatDTO));
				} else {
					throw new Exception(String.format("Failed to update ClassePersonnaliseeCandidatEntity : Candidat with id %d not found !", candidatId));
				}

				// Start user code
				
				// End user code
                
                ClassePersonnaliseeCandidatEntity updatedClassePersonnaliseeCandidatEntity = classePersonnaliseeCandidatRepository.save(classePersonnaliseeCandidatEntity);
                log.info("update() - ClassePersonnaliseeCandidatEntity with id {} updated successfully", updatedClassePersonnaliseeCandidatEntity.getId());

				// Start user code
				
				// End user code

                return classePersonnaliseeCandidatMapper.fromEntity(updatedClassePersonnaliseeCandidatEntity);
            }
        }
    }

    @Override
    public void deleteClassePersonnaliseeCandidat(Long id) {
        if (id != null) {
            ClassePersonnaliseeCandidatEntity classePersonnaliseeCandidatEntity = classePersonnaliseeCandidatRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("ClassePersonnaliseeCandidat with id " + id + " not found"));
            classePersonnaliseeCandidatRepository.delete(classePersonnaliseeCandidatEntity);
            log.info("delete() - ClassePersonnaliseeCandidat with id {} deleted successfully", id);
        } else {
            log.error("delete() - Failed to delete ClassePersonnaliseeCandidat. Id is null");
        }
    }

    @Override
    public boolean existsById(Long id) {
        return findClassePersonnaliseeCandidatById(id) != null;
    }
	
	@Override
	public void checkFields(ClassePersonnaliseeCandidatDTO classePersonnaliseeCandidatDTO) throws Exception {
	
		// Check all the mandatory fields should be set
		
		// Check Id
		if (classePersonnaliseeCandidatDTO.getId() == null) {
			throw new Exception("Attribute Id of classePersonnaliseeCandidatDTO should not be null !");
		}

		// Check classePersonnaliseeId
		if (classePersonnaliseeCandidatDTO.getClassePersonnaliseeId() == null) {
			throw new Exception("Attribute classePersonnaliseeId of classePersonnaliseeCandidatDTO should not be null !");
		}

		// Check candidatId
		if (classePersonnaliseeCandidatDTO.getCandidatId() == null) {
			throw new Exception("Attribute candidatId of classePersonnaliseeCandidatDTO should not be null !");
		}
		
		// TODO Check all the unique values
	}

	@Override
	public List<ClassePersonnaliseeCandidatDTO> getClassesPersonnaliseesByPersonne(Long personneId) {
		log.info("=== DEBUT - Recherche des classes pour personneId: {} ===", personneId);

		try {
			// Vérifiez d'abord si des entités existent
			List<ClassePersonnaliseeCandidatEntity> entities =
					repository.findByCandidatEntityAndDateSuppressionIsNull(personneId);

			log.info("=== Nombre d'entités trouvées: {} ===", entities.size());

			// Si pas d'entités, loggez pour comprendre
			if (entities.isEmpty()) {
				log.warn("Aucune entité trouvée pour personneId: {}", personneId);

				// Vérifiez si le candidat existe
				long totalCount = repository.count();
				log.info("Nombre total d'enregistrements dans la table: {}", totalCount);
			}

			// Loggez chaque entité trouvée
			entities.forEach(entity -> {
				log.info("Entité trouvée - ID: {}, PersonneId: {}, ClassePersonnaliseeId: {}, DateSuppression: {}",
						entity.getId(),
						entity.getCandidatEntity() != null ? entity.getCandidatEntity().getPersonneId() : "NULL",
						entity.getClassePersonnaliseeEntity() != null ? entity.getClassePersonnaliseeEntity().getId() : "NULL",
						entity.getDateSuppression());
			});

			List<ClassePersonnaliseeCandidatDTO> result = entities.stream()
					.map(mapper::fromEntity)
					.collect(Collectors.toList());

			log.info("=== FIN - Résultat mappé: {} éléments ===", result.size());
			return result;

		} catch (Exception e) {
			log.error("=== ERREUR lors de la recherche ===", e);
			throw e;
		}
	}
}
