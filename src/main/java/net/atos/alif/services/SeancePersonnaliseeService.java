package net.atos.alif.services;

import net.atos.alif.dto.SeancePersonnaliseeDTO;

import java.util.List;
import java.lang.Exception;

/**
 * Service for managing {@link SeancePersonnaliseeDTO} objects.
 */
public interface SeancePersonnaliseeService {

    /**
     * Save a {@link SeancePersonnaliseeDTO} object
     * @param seancePersonnaliseeDTO The DTO object
     * @return  The stored {@link SeancePersonnaliseeDTO} object
	 */
    SeancePersonnaliseeDTO createSeancePersonnalisee(SeancePersonnaliseeDTO seancePersonnaliseeDTO) throws Exception;

    /**
     * Find By id a {@link SeancePersonnaliseeDTO} object by its id
     * @param id The id of the {@link SeancePersonnaliseeDTO} object
     * @return The found {@link SeancePersonnaliseeDTO} object
     */
    SeancePersonnaliseeDTO findSeancePersonnaliseeById(Long id);

    /**
     * Find all {@link SeancePersonnaliseeDTO} objects
     * @return The list of {@link SeancePersonnaliseeDTO} objects
     */
    List<SeancePersonnaliseeDTO> findAllSeancePersonnalisees();

    /**
     * Update a {@link SeancePersonnaliseeDTO} object
     * @param seancePersonnaliseeDTO The {@link SeancePersonnaliseeDTO} object
     * @return The updated {@link SeancePersonnaliseeDTO} object
     */
    SeancePersonnaliseeDTO updateSeancePersonnalisee(SeancePersonnaliseeDTO seancePersonnaliseeDTO) throws Exception;

    /**
     * Delete a {@link SeancePersonnaliseeDTO} object
     * @param id The id of the {@link SeancePersonnaliseeDTO} object
     */
    void deleteSeancePersonnalisee(Long id);

    /**
     * Check if a {@link SeancePersonnaliseeDTO} object exists
     * @param id The id of the {@link SeancePersonnaliseeDTO} object
     * @return True if the {@link SeancePersonnaliseeDTO} object exists, false otherwise
     */
    boolean existsById(Long id);
	
	/**
	 * Check fields rules of a {@link SeancePersonnaliseeDTO} object :
	 *  - All the mandatory fields should be set
	 *  - All the unique valuesControls before create/update of a {@link SeancePersonnaliseeDTO} object
	 * @param seancePersonnaliseeDTO The DTO object
	 */
	void checkFields(SeancePersonnaliseeDTO seancePersonnaliseeDTO) throws Exception;
}
