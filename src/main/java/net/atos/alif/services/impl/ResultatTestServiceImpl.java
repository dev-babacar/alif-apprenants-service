package net.atos.alif.services.impl;

import lombok.extern.slf4j.Slf4j;
import net.atos.alif.dto.ResultatTestDTO;
import net.atos.alif.dto.CandidatDTO;
import net.atos.alif.clients.dto.EvaluateurDTO;
import net.atos.alif.clients.dto.NiveauTypeTestDTO;
import net.atos.alif.entities.ResultatTestEntity;
import javax.persistence.EntityNotFoundException;
import net.atos.alif.mappers.ResultatTestMapper;
import net.atos.alif.mappers.CandidatMapper;
import net.atos.alif.repository.ResultatTestRepository;
import net.atos.alif.services.ResultatTestService;
import net.atos.alif.services.CandidatService;
import net.atos.alif.clients.EvaluateurFeignClient;
import net.atos.alif.clients.NiveauTypeTestFeignClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * Service implementation for mapping {@link ResultatTestService}
 */
@Slf4j
@Service
public class ResultatTestServiceImpl implements ResultatTestService {

    @Autowired
    private ResultatTestRepository resultatTestRepository;

    @Autowired
    private ResultatTestMapper resultatTestMapper;

    @Autowired
	private CandidatMapper candidatMapper;

    @Autowired
	private CandidatService candidatService;
	
	@Autowired
	private EvaluateurFeignClient evaluateurFeignClient;

	@Autowired
	private NiveauTypeTestFeignClient niveauTypeTestFeignClient;

    @Override
    public ResultatTestDTO createResultatTest(ResultatTestDTO resultatTestDTO) throws Exception {
        
		// ResultatTestDTO object should not be null
		if (resultatTestDTO == null) {
			throw new Exception("Failed to create ResultatTest : provided ResultatTestDTO is null !");
		} else {
            ResultatTestEntity resultatTestEntity = resultatTestMapper.toEntity(resultatTestDTO);

			// Control the object's fields
			checkFields(resultatTestDTO);
			
			// From template : service-impl-control-non-feign-client-02-template-java.tpl
			// Set mandatory foreign key CandidatEntity
			Long candidatId = resultatTestDTO.getCandidatId();
			CandidatDTO candidatDTO = candidatService.findCandidatById(candidatId);
			if (candidatDTO != null) {
				resultatTestEntity.setCandidatEntity(candidatMapper.toEntity(candidatDTO));
			} else {
				throw new Exception(String.format("Failed to create ResultatTestEntity : Candidat with id %d not found !", candidatId));
			}

			// From template : service-impl-control-feign-client-02-template-java.tpl
			// Set mandatory foreign key EvaluateurEntity
			EvaluateurDTO evaluateurDTO = null;
			if (evaluateurFeignClient != null) {
				Long evaluateurId = resultatTestDTO.getEvaluateurId();
				evaluateurDTO = evaluateurFeignClient.findEvaluateurById(evaluateurId).getBody();
				if (evaluateurDTO != null) {
					resultatTestEntity.setEvaluateurId(evaluateurId);
				} else {
					throw new Exception(String.format("Failed to create ResultatTestEntity : Evaluateur with id %d not found !", evaluateurId));
				}
			} else {
				throw new Exception(String.format("Failed to create ResultatTestEntity : Evaluateur feign client not loaded !"));
			}

			// From template : service-impl-control-feign-client-02-template-java.tpl
			// Set mandatory foreign key NiveauTypeTestEntity
			NiveauTypeTestDTO niveauTypeTestDTO = null;
			if (niveauTypeTestFeignClient != null) {
				Long niveauTypeTestId = resultatTestDTO.getNiveauTypeTestId();
				niveauTypeTestDTO = niveauTypeTestFeignClient.findNiveauTypeTestById(niveauTypeTestId).getBody();
				if (niveauTypeTestDTO != null) {
					resultatTestEntity.setNiveauTypeTestId(niveauTypeTestId);
				} else {
					throw new Exception(String.format("Failed to create ResultatTestEntity : NiveauTypeTest with id %d not found !", niveauTypeTestId));
				}
			} else {
				throw new Exception(String.format("Failed to create ResultatTestEntity : NiveauTypeTest feign client not loaded !"));
			}
			
			// Start user code
			
			// End user code

            ResultatTestEntity createdResultatTestEntity = resultatTestRepository.save(resultatTestEntity);
            log.info("save() - ResultatTest with id {} created successfully", createdResultatTestEntity.getId());

			// Start user code
			
			// End user code

            return resultatTestMapper.fromEntity(createdResultatTestEntity);
        }
    }

    @Override
    public ResultatTestDTO findResultatTestById(Long id) {
		if (id != null) {
			Optional<ResultatTestEntity> optionalResultatTestEntity = resultatTestRepository.findById(id);
			if (optionalResultatTestEntity.isPresent()) {
				return resultatTestMapper.fromEntity(optionalResultatTestEntity.get());
			}
		}
		return null;
    }

    @Override
    public List<ResultatTestDTO> findAllResultatTests() {
        List<ResultatTestEntity> resultatTestEntityList = resultatTestRepository.findAll();
        List<ResultatTestDTO> ResultatTestDTOList = resultatTestEntityList
                .stream()
                .map(resultatTestMapper::fromEntity)
                .collect(Collectors.toList());
        log.info("findAll() - {} resultatTestEntityList found", ResultatTestDTOList.size());
        return ResultatTestDTOList;
    }

    @Override
    public ResultatTestDTO updateResultatTest(ResultatTestDTO resultatTestDTO) throws Exception {

		// ResultatTestDTO object should not be null
		if (resultatTestDTO == null) {
			throw new Exception("Failed to update ResultatTest : provided ResultatTestDTO is null !");
		} else {
		
			// Control the object's fields
			checkFields(resultatTestDTO);

            Long resultatTestDTOId = resultatTestDTO.getId();
            ResultatTestEntity resultatTestEntity = resultatTestRepository.findById(resultatTestDTOId).orElse(null);

            if (resultatTestEntity == null) {
				throw new Exception(String.format("Failed to update ResultatTest : ResultatTest with id %d not found !", resultatTestDTOId));
			} else {
				
				// Copy attributes
				resultatTestEntity.setId(resultatTestDTO.getId());
				resultatTestEntity.setDate(resultatTestDTO.getDate());
				resultatTestEntity.setStatut(resultatTestDTO.getStatut());
				resultatTestEntity.setCommentaires(resultatTestDTO.getCommentaires());
				resultatTestEntity.setDateSuppression(resultatTestDTO.getDateSuppression());

				
				// From template : service-impl-control-non-feign-client-02-template-java.tpl
				// Set mandatory foreign key CandidatEntity
				Long candidatId = resultatTestDTO.getCandidatId();
				CandidatDTO candidatDTO = candidatService.findCandidatById(candidatId);
				if (candidatDTO != null) {
					resultatTestEntity.setCandidatEntity(candidatMapper.toEntity(candidatDTO));
				} else {
					throw new Exception(String.format("Failed to update ResultatTestEntity : Candidat with id %d not found !", candidatId));
				}

				// From template : service-impl-control-feign-client-02-template-java.tpl
				// Set mandatory foreign key EvaluateurEntity
				EvaluateurDTO evaluateurDTO = null;
				if (evaluateurFeignClient != null) {
					Long evaluateurId = resultatTestDTO.getEvaluateurId();
					evaluateurDTO = evaluateurFeignClient.findEvaluateurById(evaluateurId).getBody();
					if (evaluateurDTO != null) {
						resultatTestEntity.setEvaluateurId(evaluateurId);
					} else {
						throw new Exception(String.format("Failed to update ResultatTestEntity : Evaluateur with id %d not found !", evaluateurId));
					}
				} else {
					throw new Exception(String.format("Failed to update ResultatTestEntity : Evaluateur feign client not loaded !"));
				}

				// From template : service-impl-control-feign-client-02-template-java.tpl
				// Set mandatory foreign key NiveauTypeTestEntity
				NiveauTypeTestDTO niveauTypeTestDTO = null;
				if (niveauTypeTestFeignClient != null) {
					Long niveauTypeTestId = resultatTestDTO.getNiveauTypeTestId();
					niveauTypeTestDTO = niveauTypeTestFeignClient.findNiveauTypeTestById(niveauTypeTestId).getBody();
					if (niveauTypeTestDTO != null) {
						resultatTestEntity.setNiveauTypeTestId(niveauTypeTestId);
					} else {
						throw new Exception(String.format("Failed to update ResultatTestEntity : NiveauTypeTest with id %d not found !", niveauTypeTestId));
					}
				} else {
					throw new Exception(String.format("Failed to update ResultatTestEntity : NiveauTypeTest feign client not loaded !"));
				}

				// Start user code
				
				// End user code
                
                ResultatTestEntity updatedResultatTestEntity = resultatTestRepository.save(resultatTestEntity);
                log.info("update() - ResultatTestEntity with id {} updated successfully", updatedResultatTestEntity.getId());

				// Start user code
				
				// End user code

                return resultatTestMapper.fromEntity(updatedResultatTestEntity);
            }
        }
    }

    @Override
    public void deleteResultatTest(Long id) {
        if (id != null) {
            ResultatTestEntity resultatTestEntity = resultatTestRepository.findById(id)
                    .orElseThrow(() -> new EntityNotFoundException("ResultatTest with id " + id + " not found"));
            resultatTestRepository.delete(resultatTestEntity);
            log.info("delete() - ResultatTest with id {} deleted successfully", id);
        } else {
            log.error("delete() - Failed to delete ResultatTest. Id is null");
        }
    }

    @Override
    public boolean existsById(Long id) {
        return findResultatTestById(id) != null;
    }
	
	@Override
	public void checkFields(ResultatTestDTO resultatTestDTO) throws Exception {
	
		// Check all the mandatory fields should be set
		
		// Check Id
		if (resultatTestDTO.getId() == null) {
			throw new Exception("Attribute Id of resultatTestDTO should not be null !");
		}

		// Check Date
		if (resultatTestDTO.getDate() == null) {
			throw new Exception("Attribute Date of resultatTestDTO should not be null !");
		}

		// Check Statut
		if (resultatTestDTO.getStatut() == null) {
			throw new Exception("Attribute Statut of resultatTestDTO should not be null !");
		}

		// Check Commentaires
		if (resultatTestDTO.getCommentaires() == null) {
			throw new Exception("Attribute Commentaires of resultatTestDTO should not be null !");
		}

		// Check candidatId
		if (resultatTestDTO.getCandidatId() == null) {
			throw new Exception("Attribute candidatId of resultatTestDTO should not be null !");
		}

		// Check evaluateurId
		if (resultatTestDTO.getEvaluateurId() == null) {
			throw new Exception("Attribute evaluateurId of resultatTestDTO should not be null !");
		}

		// Check niveauTypeTestId
		if (resultatTestDTO.getNiveauTypeTestId() == null) {
			throw new Exception("Attribute niveauTypeTestId of resultatTestDTO should not be null !");
		}
		
		// TODO Check all the unique values
	}
}
