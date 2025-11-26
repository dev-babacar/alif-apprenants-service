package net.atos.alif.services.impl;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.dto.SeancePersonnaliseeDTO;
import net.atos.alif.dto.ClassePersonnaliseeDTO;
import net.atos.alif.clients.dto.SeanceDTO;
import net.atos.alif.entities.SeancePersonnaliseeEntity;
import javax.persistence.EntityNotFoundException;
import net.atos.alif.mappers.SeancePersonnaliseeMapper;
import net.atos.alif.mappers.ClassePersonnaliseeMapper;
import net.atos.alif.repository.SeancePersonnaliseeRepository;
import net.atos.alif.services.SeancePersonnaliseeService;
import net.atos.alif.services.ClassePersonnaliseeService;
import net.atos.alif.clients.SeanceFeignClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for mapping {@link SeancePersonnaliseeService}
 */
@Slf4j
@Service
public class SeancePersonnaliseeServiceImpl implements SeancePersonnaliseeService {

    @Autowired
    private SeancePersonnaliseeRepository seancePersonnaliseeRepository;

    @Autowired
    private SeancePersonnaliseeMapper seancePersonnaliseeMapper;

    @Autowired
	private ClassePersonnaliseeMapper classePersonnaliseeMapper;

    @Autowired
	private ClassePersonnaliseeService classePersonnaliseeService;
	
	@Autowired
	private SeanceFeignClient seanceFeignClient;

    @Override
    public SeancePersonnaliseeDTO createSeancePersonnalisee(SeancePersonnaliseeDTO seancePersonnaliseeDTO) throws Exception {
        
		// SeancePersonnaliseeDTO object should not be null
		if (seancePersonnaliseeDTO == null) {
			throw new Exception("Failed to create SeancePersonnalisee : provided SeancePersonnaliseeDTO is null !");
		} else {
            SeancePersonnaliseeEntity seancePersonnaliseeEntity = seancePersonnaliseeMapper.toEntity(seancePersonnaliseeDTO);

			// Control the object's fields
			checkFields(seancePersonnaliseeDTO);
			
			// From template : service-impl-control-non-feign-client-02-template-java.tpl
			// Set mandatory foreign key ClassePersonnaliseeEntity
			Long classePersonnaliseeId = seancePersonnaliseeDTO.getClassePersonnaliseeId();
			ClassePersonnaliseeDTO classePersonnaliseeDTO = classePersonnaliseeService.findClassePersonnaliseeById(classePersonnaliseeId);
			if (classePersonnaliseeDTO != null) {
				seancePersonnaliseeEntity.setClassePersonnaliseeEntity(classePersonnaliseeMapper.toEntity(classePersonnaliseeDTO));
			} else {
				throw new Exception(String.format("Failed to create SeancePersonnaliseeEntity : ClassePersonnalisee with id %d not found !", classePersonnaliseeId));
			}

			// From template : service-impl-control-feign-client-02-template-java.tpl
			// Set mandatory foreign key SeanceEntity
			SeanceDTO seanceDTO = null;
			if (seanceFeignClient != null) {
				Long seanceId = seancePersonnaliseeDTO.getSeanceId();
				seanceDTO = seanceFeignClient.findSeanceById(seanceId).getBody();
				if (seanceDTO != null) {
					seancePersonnaliseeEntity.setSeanceId(seanceId);
				} else {
					throw new Exception(String.format("Failed to create SeancePersonnaliseeEntity : Seance with id %d not found !", seanceId));
				}
			} else {
				throw new Exception(String.format("Failed to create SeancePersonnaliseeEntity : Seance feign client not loaded !"));
			}
			
			// Start user code
			
			// End user code

            SeancePersonnaliseeEntity createdSeancePersonnaliseeEntity = seancePersonnaliseeRepository.save(seancePersonnaliseeEntity);
            log.info("save() - SeancePersonnalisee with id {} created successfully", createdSeancePersonnaliseeEntity.getId());

			// Start user code
			
			// End user code

            return seancePersonnaliseeMapper.fromEntity(createdSeancePersonnaliseeEntity);
        }
    }

    @Override
    public SeancePersonnaliseeDTO findSeancePersonnaliseeById(Long id) {
		if (id != null) {
			Optional<SeancePersonnaliseeEntity> optionalSeancePersonnaliseeEntity = seancePersonnaliseeRepository.findById(id);
			if (optionalSeancePersonnaliseeEntity.isPresent()) {
				return seancePersonnaliseeMapper.fromEntity(optionalSeancePersonnaliseeEntity.get());
			}
		}
		return null;
    }

    @Override
    public List<SeancePersonnaliseeDTO> findAllSeancePersonnalisees() {
        List<SeancePersonnaliseeEntity> seancePersonnaliseeEntityList = seancePersonnaliseeRepository.findAll();
        List<SeancePersonnaliseeDTO> SeancePersonnaliseeDTOList = seancePersonnaliseeEntityList
                .stream()
                .map(seancePersonnaliseeMapper::fromEntity)
                .collect(Collectors.toList());
        log.info("findAll() - {} seancePersonnaliseeEntityList found", SeancePersonnaliseeDTOList.size());
        return SeancePersonnaliseeDTOList;
    }

    @Override
    public SeancePersonnaliseeDTO updateSeancePersonnalisee(SeancePersonnaliseeDTO seancePersonnaliseeDTO) throws Exception {

		// SeancePersonnaliseeDTO object should not be null
		if (seancePersonnaliseeDTO == null) {
			throw new Exception("Failed to update SeancePersonnalisee : provided SeancePersonnaliseeDTO is null !");
		} else {
		
			// Control the object's fields
			checkFields(seancePersonnaliseeDTO);

            Long seancePersonnaliseeDTOId = seancePersonnaliseeDTO.getId();
            SeancePersonnaliseeEntity seancePersonnaliseeEntity = seancePersonnaliseeRepository.findById(seancePersonnaliseeDTOId).orElse(null);

            if (seancePersonnaliseeEntity == null) {
				throw new Exception(String.format("Failed to update SeancePersonnalisee : SeancePersonnalisee with id %d not found !", seancePersonnaliseeDTOId));
			} else {
				
				// Copy attributes
				seancePersonnaliseeEntity.setId(seancePersonnaliseeDTO.getId());
				seancePersonnaliseeEntity.setDateSuppression(seancePersonnaliseeDTO.getDateSuppression());

				
				// From template : service-impl-control-non-feign-client-02-template-java.tpl
				// Set mandatory foreign key ClassePersonnaliseeEntity
				Long classePersonnaliseeId = seancePersonnaliseeDTO.getClassePersonnaliseeId();
				ClassePersonnaliseeDTO classePersonnaliseeDTO = classePersonnaliseeService.findClassePersonnaliseeById(classePersonnaliseeId);
				if (classePersonnaliseeDTO != null) {
					seancePersonnaliseeEntity.setClassePersonnaliseeEntity(classePersonnaliseeMapper.toEntity(classePersonnaliseeDTO));
				} else {
					throw new Exception(String.format("Failed to update SeancePersonnaliseeEntity : ClassePersonnalisee with id %d not found !", classePersonnaliseeId));
				}

				// From template : service-impl-control-feign-client-02-template-java.tpl
				// Set mandatory foreign key SeanceEntity
				SeanceDTO seanceDTO = null;
				if (seanceFeignClient != null) {
					Long seanceId = seancePersonnaliseeDTO.getSeanceId();
					seanceDTO = seanceFeignClient.findSeanceById(seanceId).getBody();
					if (seanceDTO != null) {
						seancePersonnaliseeEntity.setSeanceId(seanceId);
					} else {
						throw new Exception(String.format("Failed to update SeancePersonnaliseeEntity : Seance with id %d not found !", seanceId));
					}
				} else {
					throw new Exception(String.format("Failed to update SeancePersonnaliseeEntity : Seance feign client not loaded !"));
				}

				// Start user code
				
				// End user code
                
                SeancePersonnaliseeEntity updatedSeancePersonnaliseeEntity = seancePersonnaliseeRepository.save(seancePersonnaliseeEntity);
                log.info("update() - SeancePersonnaliseeEntity with id {} updated successfully", updatedSeancePersonnaliseeEntity.getId());

				// Start user code
				
				// End user code

                return seancePersonnaliseeMapper.fromEntity(updatedSeancePersonnaliseeEntity);
            }
        }
    }

    @Override
    public void deleteSeancePersonnalisee(Long id) {
        if (id != null) {
            SeancePersonnaliseeEntity seancePersonnaliseeEntity = seancePersonnaliseeRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("SeancePersonnalisee with id " + id + " not found"));
            seancePersonnaliseeRepository.delete(seancePersonnaliseeEntity);
            log.info("delete() - SeancePersonnalisee with id {} deleted successfully", id);
        } else {
            log.error("delete() - Failed to delete SeancePersonnalisee. Id is null");
        }
    }

    @Override
    public boolean existsById(Long id) {
        return findSeancePersonnaliseeById(id) != null;
    }
	
	@Override
	public void checkFields(SeancePersonnaliseeDTO seancePersonnaliseeDTO) throws Exception {
	
		// Check all the mandatory fields should be set
		
		// Check Id
		if (seancePersonnaliseeDTO.getId() == null) {
			throw new Exception("Attribute Id of seancePersonnaliseeDTO should not be null !");
		}

		// Check classePersonnaliseeId
		if (seancePersonnaliseeDTO.getClassePersonnaliseeId() == null) {
			throw new Exception("Attribute classePersonnaliseeId of seancePersonnaliseeDTO should not be null !");
		}

		// Check seanceId
		if (seancePersonnaliseeDTO.getSeanceId() == null) {
			throw new Exception("Attribute seanceId of seancePersonnaliseeDTO should not be null !");
		}
		
		// TODO Check all the unique values
	}
}
