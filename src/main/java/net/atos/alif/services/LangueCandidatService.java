package net.atos.alif.services;

import net.atos.alif.dto.LangueCandidatDTO;

import java.util.List;
import java.lang.Exception;

/**
 * Service for managing {@link LangueCandidatDTO} objects.
 */
public interface LangueCandidatService {

    /**
     * Save a {@link LangueCandidatDTO} object
     * @param langueCandidatDTO The DTO object
     * @return  The stored {@link LangueCandidatDTO} object
	 */
    LangueCandidatDTO createLangueCandidat(LangueCandidatDTO langueCandidatDTO) throws Exception;

    /**
     * Find By id a {@link LangueCandidatDTO} object by its id
     * @param id The id of the {@link LangueCandidatDTO} object
     * @return The found {@link LangueCandidatDTO} object
     */
    LangueCandidatDTO findLangueCandidatById(Long id);

    /**
     * Find all {@link LangueCandidatDTO} objects
     * @return The list of {@link LangueCandidatDTO} objects
     */
    List<LangueCandidatDTO> findAllLangueCandidats();

    /**
     * Update a {@link LangueCandidatDTO} object
     * @param langueCandidatDTO The {@link LangueCandidatDTO} object
     * @return The updated {@link LangueCandidatDTO} object
     */
    LangueCandidatDTO updateLangueCandidat(LangueCandidatDTO langueCandidatDTO) throws Exception;

    /**
     * Delete a {@link LangueCandidatDTO} object
     * @param id The id of the {@link LangueCandidatDTO} object
     */
    void deleteLangueCandidat(Long id);

    /**
     * Check if a {@link LangueCandidatDTO} object exists
     * @param id The id of the {@link LangueCandidatDTO} object
     * @return True if the {@link LangueCandidatDTO} object exists, false otherwise
     */
    boolean existsById(Long id);
	
	/**
	 * Check fields rules of a {@link LangueCandidatDTO} object :
	 *  - All the mandatory fields should be set
	 *  - All the unique valuesControls before create/update of a {@link LangueCandidatDTO} object
	 * @param langueCandidatDTO The DTO object
	 */
	void checkFields(LangueCandidatDTO langueCandidatDTO) throws Exception;
}
