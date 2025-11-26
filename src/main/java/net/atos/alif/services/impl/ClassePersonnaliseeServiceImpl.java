package net.atos.alif.services.impl;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.dto.ClassePersonnaliseeDTO;
import net.atos.alif.clients.dto.NiveauDTO;
import net.atos.alif.clients.dto.FormateurDTO;
import net.atos.alif.entities.ClassePersonnaliseeEntity;
import javax.persistence.EntityNotFoundException;
import net.atos.alif.mappers.ClassePersonnaliseeMapper;

import net.atos.alif.repository.ClassePersonnaliseeRepository;
import net.atos.alif.services.ClassePersonnaliseeService;

import net.atos.alif.clients.NiveauFeignClient;
import net.atos.alif.clients.FormateurFeignClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for mapping {@link ClassePersonnaliseeService}
 */
@Slf4j
@Service
public class ClassePersonnaliseeServiceImpl implements ClassePersonnaliseeService {

    @Autowired
    private ClassePersonnaliseeRepository classePersonnaliseeRepository;

    @Autowired
    private ClassePersonnaliseeMapper classePersonnaliseeMapper;

	@Autowired
	private NiveauFeignClient niveauFeignClient;

	@Autowired
	private FormateurFeignClient formateurFeignClient;

    @Override
    public ClassePersonnaliseeDTO createClassePersonnalisee(ClassePersonnaliseeDTO classePersonnaliseeDTO) throws Exception {
        
		// ClassePersonnaliseeDTO object should not be null
		if (classePersonnaliseeDTO == null) {
			throw new Exception("Failed to create ClassePersonnalisee : provided ClassePersonnaliseeDTO is null !");
		} else {
            ClassePersonnaliseeEntity classePersonnaliseeEntity = classePersonnaliseeMapper.toEntity(classePersonnaliseeDTO);

			// Control the object's fields
			checkFields(classePersonnaliseeDTO);
			
			// From template : service-impl-control-feign-client-02-template-java.tpl
			// Set mandatory foreign key NiveauEntity
			NiveauDTO niveauDTO = null;
			if (niveauFeignClient != null) {
				Long niveauId = classePersonnaliseeDTO.getNiveauId();
				niveauDTO = niveauFeignClient.findNiveauById(niveauId).getBody();
				if (niveauDTO != null) {
					classePersonnaliseeEntity.setNiveauId(niveauId);
				} else {
					throw new Exception(String.format("Failed to create ClassePersonnaliseeEntity : Niveau with id %d not found !", niveauId));
				}
			} else {
				throw new Exception(String.format("Failed to create ClassePersonnaliseeEntity : Niveau feign client not loaded !"));
			}

			// From template : service-impl-control-feign-client-02-template-java.tpl
			// Set mandatory foreign key FormateurEntity
			FormateurDTO formateurDTO = null;
			if (formateurFeignClient != null) {
				Long formateurId = classePersonnaliseeDTO.getFormateurId();
				formateurDTO = formateurFeignClient.findFormateurById(formateurId).getBody();
				if (formateurDTO != null) {
					classePersonnaliseeEntity.setFormateurId(formateurId);
				} else {
					throw new Exception(String.format("Failed to create ClassePersonnaliseeEntity : Formateur with id %d not found !", formateurId));
				}
			} else {
				throw new Exception(String.format("Failed to create ClassePersonnaliseeEntity : Formateur feign client not loaded !"));
			}
			
			// Start user code
			
			// End user code

            ClassePersonnaliseeEntity createdClassePersonnaliseeEntity = classePersonnaliseeRepository.save(classePersonnaliseeEntity);
            log.info("save() - ClassePersonnalisee with id {} created successfully", createdClassePersonnaliseeEntity.getId());

			// Start user code
			
			// End user code

            return classePersonnaliseeMapper.fromEntity(createdClassePersonnaliseeEntity);
        }
    }

    @Override
    public ClassePersonnaliseeDTO findClassePersonnaliseeById(Long id) {
		if (id != null) {
			Optional<ClassePersonnaliseeEntity> optionalClassePersonnaliseeEntity = classePersonnaliseeRepository.findById(id);
			if (optionalClassePersonnaliseeEntity.isPresent()) {
				return classePersonnaliseeMapper.fromEntity(optionalClassePersonnaliseeEntity.get());
			}
		}
		return null;
    }

    @Override
    public List<ClassePersonnaliseeDTO> findAllClassePersonnalisees() {
        List<ClassePersonnaliseeEntity> classePersonnaliseeEntityList = classePersonnaliseeRepository.findAll();
        List<ClassePersonnaliseeDTO> ClassePersonnaliseeDTOList = classePersonnaliseeEntityList
                .stream()
                .map(classePersonnaliseeMapper::fromEntity)
                .collect(Collectors.toList());
        log.info("findAll() - {} classePersonnaliseeEntityList found", ClassePersonnaliseeDTOList.size());
        return ClassePersonnaliseeDTOList;
    }

    @Override
    public ClassePersonnaliseeDTO updateClassePersonnalisee(ClassePersonnaliseeDTO classePersonnaliseeDTO) throws Exception {

		// ClassePersonnaliseeDTO object should not be null
		if (classePersonnaliseeDTO == null) {
			throw new Exception("Failed to update ClassePersonnalisee : provided ClassePersonnaliseeDTO is null !");
		} else {
		
			// Control the object's fields
			checkFields(classePersonnaliseeDTO);

            Long classePersonnaliseeDTOId = classePersonnaliseeDTO.getId();
            ClassePersonnaliseeEntity classePersonnaliseeEntity = classePersonnaliseeRepository.findById(classePersonnaliseeDTOId).orElse(null);

            if (classePersonnaliseeEntity == null) {
				throw new Exception(String.format("Failed to update ClassePersonnalisee : ClassePersonnalisee with id %d not found !", classePersonnaliseeDTOId));
			} else {
				
				// Copy attributes
				classePersonnaliseeEntity.setId(classePersonnaliseeDTO.getId());
				classePersonnaliseeEntity.setStatut(classePersonnaliseeDTO.getStatut());
				classePersonnaliseeEntity.setMode(classePersonnaliseeDTO.getMode());
				classePersonnaliseeEntity.setDateSuppression(classePersonnaliseeDTO.getDateSuppression());
				//classePersonnaliseeEntity.setClassePersonnaliseeCandidatList(classePersonnaliseeDTO.getClassePersonnaliseeCandidatList());
				//classePersonnaliseeEntity.setSeancePersonnaliseeList(classePersonnaliseeDTO.getSeancePersonnaliseeList());

				
				// From template : service-impl-control-feign-client-02-template-java.tpl
				// Set mandatory foreign key NiveauEntity
				NiveauDTO niveauDTO = null;
				if (niveauFeignClient != null) {
					Long niveauId = classePersonnaliseeDTO.getNiveauId();
					niveauDTO = niveauFeignClient.findNiveauById(niveauId).getBody();
					if (niveauDTO != null) {
						classePersonnaliseeEntity.setNiveauId(niveauId);
					} else {
						throw new Exception(String.format("Failed to update ClassePersonnaliseeEntity : Niveau with id %d not found !", niveauId));
					}
				} else {
					throw new Exception(String.format("Failed to update ClassePersonnaliseeEntity : Niveau feign client not loaded !"));
				}

				// From template : service-impl-control-feign-client-02-template-java.tpl
				// Set mandatory foreign key FormateurEntity
				FormateurDTO formateurDTO = null;
				if (formateurFeignClient != null) {
					Long formateurId = classePersonnaliseeDTO.getFormateurId();
					formateurDTO = formateurFeignClient.findFormateurById(formateurId).getBody();
					if (formateurDTO != null) {
						classePersonnaliseeEntity.setFormateurId(formateurId);
					} else {
						throw new Exception(String.format("Failed to update ClassePersonnaliseeEntity : Formateur with id %d not found !", formateurId));
					}
				} else {
					throw new Exception(String.format("Failed to update ClassePersonnaliseeEntity : Formateur feign client not loaded !"));
				}

				// Start user code
				
				// End user code
                
                ClassePersonnaliseeEntity updatedClassePersonnaliseeEntity = classePersonnaliseeRepository.save(classePersonnaliseeEntity);
                log.info("update() - ClassePersonnaliseeEntity with id {} updated successfully", updatedClassePersonnaliseeEntity.getId());

				// Start user code
				
				// End user code

                return classePersonnaliseeMapper.fromEntity(updatedClassePersonnaliseeEntity);
            }
        }
    }

    @Override
    public void deleteClassePersonnalisee(Long id) {
        if (id != null) {
            ClassePersonnaliseeEntity classePersonnaliseeEntity = classePersonnaliseeRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("ClassePersonnalisee with id " + id + " not found"));
            classePersonnaliseeRepository.delete(classePersonnaliseeEntity);
            log.info("delete() - ClassePersonnalisee with id {} deleted successfully", id);
        } else {
            log.error("delete() - Failed to delete ClassePersonnalisee. Id is null");
        }
    }

    @Override
    public boolean existsById(Long id) {
        return findClassePersonnaliseeById(id) != null;
    }
	
	@Override
	public void checkFields(ClassePersonnaliseeDTO classePersonnaliseeDTO) throws Exception {
	
		// Check all the mandatory fields should be set
		
		// Check Id
		//
	/*	if (classePersonnaliseeDTO.getId() == null) {
			throw new Exception("Attribute Id of classePersonnaliseeDTO should not be null !");
		}*/

		// Check Statut
		if (classePersonnaliseeDTO.getStatut() == null) {
			throw new Exception("Attribute Statut of classePersonnaliseeDTO should not be null !");
		}

		// Check Mode
		if (classePersonnaliseeDTO.getMode() == null) {
			throw new Exception("Attribute Mode of classePersonnaliseeDTO should not be null !");
		}

		// Check niveauId
		if (classePersonnaliseeDTO.getNiveauId() == null) {
			throw new Exception("Attribute niveauId of classePersonnaliseeDTO should not be null !");
		}

		// Check formateurId
		if (classePersonnaliseeDTO.getFormateurId() == null) {
			throw new Exception("Attribute formateurId of classePersonnaliseeDTO should not be null !");
		}
		
		// TODO Check all the unique values
	}
}
