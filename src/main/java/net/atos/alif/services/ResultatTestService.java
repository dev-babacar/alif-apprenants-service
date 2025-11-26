package net.atos.alif.services;

import net.atos.alif.dto.ResultatTestDTO;

import java.util.List;
import java.lang.Exception;

/**
 * Service for managing {@link ResultatTestDTO} objects.
 */
public interface ResultatTestService {

    /**
     * Save a {@link ResultatTestDTO} object
     * @param resultatTestDTO The DTO object
     * @return  The stored {@link ResultatTestDTO} object
	 */
    ResultatTestDTO createResultatTest(ResultatTestDTO resultatTestDTO) throws Exception;

    /**
     * Find By id a {@link ResultatTestDTO} object by its id
     * @param id The id of the {@link ResultatTestDTO} object
     * @return The found {@link ResultatTestDTO} object
     */
    ResultatTestDTO findResultatTestById(Long id);

    /**
     * Find all {@link ResultatTestDTO} objects
     * @return The list of {@link ResultatTestDTO} objects
     */
    List<ResultatTestDTO> findAllResultatTests();

    /**
     * Update a {@link ResultatTestDTO} object
     * @param resultatTestDTO The {@link ResultatTestDTO} object
     * @return The updated {@link ResultatTestDTO} object
     */
    ResultatTestDTO updateResultatTest(ResultatTestDTO resultatTestDTO) throws Exception;

    /**
     * Delete a {@link ResultatTestDTO} object
     * @param id The id of the {@link ResultatTestDTO} object
     */
    void deleteResultatTest(Long id);

    /**
     * Check if a {@link ResultatTestDTO} object exists
     * @param id The id of the {@link ResultatTestDTO} object
     * @return True if the {@link ResultatTestDTO} object exists, false otherwise
     */
    boolean existsById(Long id);
	
	/**
	 * Check fields rules of a {@link ResultatTestDTO} object :
	 *  - All the mandatory fields should be set
	 *  - All the unique valuesControls before create/update of a {@link ResultatTestDTO} object
	 * @param resultatTestDTO The DTO object
	 */
	void checkFields(ResultatTestDTO resultatTestDTO) throws Exception;
}
