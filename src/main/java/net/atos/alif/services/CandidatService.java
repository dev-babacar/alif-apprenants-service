package net.atos.alif.services;

import net.atos.alif.dto.CandidatDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.lang.Exception;

/**
 * Service for managing {@link CandidatDTO} objects.
 */
public interface CandidatService {

    /**
     * Save a {@link CandidatDTO} object
     * @param candidatDTO The DTO object
     * @return  The stored {@link CandidatDTO} object
	 */
    CandidatDTO createCandidat(CandidatDTO candidatDTO) throws Exception;

    /**
     * Find By id a {@link CandidatDTO} object by its id
     * @param id The id of the {@link CandidatDTO} object
     * @return The found {@link CandidatDTO} object
     */
    CandidatDTO findCandidatById(Long id);

    /**
     * Find all {@link CandidatDTO} objects
     * @return The list of {@link CandidatDTO} objects
     */
    List<CandidatDTO> findAllCandidats();

    /**
     * Update a {@link CandidatDTO} object
     * @param candidatDTO The {@link CandidatDTO} object
     * @return The updated {@link CandidatDTO} object
     */
    CandidatDTO updateCandidat(CandidatDTO candidatDTO) throws Exception;

    /**
     * Delete a {@link CandidatDTO} object
     * @param id The id of the {@link CandidatDTO} object
     */
    void deleteCandidat(Long id);

    /**
     * Check if a {@link CandidatDTO} object exists
     * @param id The id of the {@link CandidatDTO} object
     * @return True if the {@link CandidatDTO} object exists, false otherwise
     */
    boolean existsById(Long id);
	
	/**
	 * Check fields rules of a {@link CandidatDTO} object :
	 *  - All the mandatory fields should be set
	 *  - All the unique valuesControls before create/update of a {@link CandidatDTO} object
	 * @param candidatDTO The DTO object
	 */
	void checkFields(CandidatDTO candidatDTO) throws Exception;


    /**
     * Find all {@link CandidatDTO} objects with pagination support.
     *
     * @param pageable Pagination information.
     * @return A page of {@link CandidatDTO} objects.
     */
    Page<CandidatDTO> findAllCandidatsPageable(Pageable pageable);
}
