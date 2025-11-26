package net.atos.alif.services;

import net.atos.alif.dto.RemiseSpecifiqueDTO;

import java.util.List;
import java.lang.Exception;

/**
 * Service for managing {@link RemiseSpecifiqueDTO} objects.
 */
public interface RemiseSpecifiqueService {

    /**
     * Save a {@link RemiseSpecifiqueDTO} object
     * @param remiseSpecifiqueDTO The DTO object
     * @return  The stored {@link RemiseSpecifiqueDTO} object
	 */
    RemiseSpecifiqueDTO createRemiseSpecifique(RemiseSpecifiqueDTO remiseSpecifiqueDTO) throws Exception;

    /**
     * Find By id a {@link RemiseSpecifiqueDTO} object by its id
     * @param id The id of the {@link RemiseSpecifiqueDTO} object
     * @return The found {@link RemiseSpecifiqueDTO} object
     */
    RemiseSpecifiqueDTO findRemiseSpecifiqueById(Long id);

    /**
     * Find all {@link RemiseSpecifiqueDTO} objects
     * @return The list of {@link RemiseSpecifiqueDTO} objects
     */
    List<RemiseSpecifiqueDTO> findAllRemiseSpecifiques();

    /**
     * Update a {@link RemiseSpecifiqueDTO} object
     * @param remiseSpecifiqueDTO The {@link RemiseSpecifiqueDTO} object
     * @return The updated {@link RemiseSpecifiqueDTO} object
     */
    RemiseSpecifiqueDTO updateRemiseSpecifique(RemiseSpecifiqueDTO remiseSpecifiqueDTO) throws Exception;

    /**
     * Delete a {@link RemiseSpecifiqueDTO} object
     * @param id The id of the {@link RemiseSpecifiqueDTO} object
     */
    void deleteRemiseSpecifique(Long id);

    /**
     * Check if a {@link RemiseSpecifiqueDTO} object exists
     * @param id The id of the {@link RemiseSpecifiqueDTO} object
     * @return True if the {@link RemiseSpecifiqueDTO} object exists, false otherwise
     */
    boolean existsById(Long id);
	
	/**
	 * Check fields rules of a {@link RemiseSpecifiqueDTO} object :
	 *  - All the mandatory fields should be set
	 *  - All the unique valuesControls before create/update of a {@link RemiseSpecifiqueDTO} object
	 * @param remiseSpecifiqueDTO The DTO object
	 */
	void checkFields(RemiseSpecifiqueDTO remiseSpecifiqueDTO) throws Exception;
}
