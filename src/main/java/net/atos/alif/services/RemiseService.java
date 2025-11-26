package net.atos.alif.services;

import net.atos.alif.dto.RemiseDTO;

import java.util.List;
import java.lang.Exception;

/**
 * Service for managing {@link RemiseDTO} objects.
 */
public interface RemiseService {

    /**
     * Save a {@link RemiseDTO} object
     * @param remiseDTO The DTO object
     * @return  The stored {@link RemiseDTO} object
	 */
    RemiseDTO createRemise(RemiseDTO remiseDTO) throws Exception;

    /**
     * Find By id a {@link RemiseDTO} object by its id
     * @param id The id of the {@link RemiseDTO} object
     * @return The found {@link RemiseDTO} object
     */
    RemiseDTO findRemiseById(Long id);

    /**
     * Find all {@link RemiseDTO} objects
     * @return The list of {@link RemiseDTO} objects
     */
    List<RemiseDTO> findAllRemises();

    /**
     * Update a {@link RemiseDTO} object
     * @param remiseDTO The {@link RemiseDTO} object
     * @return The updated {@link RemiseDTO} object
     */
    RemiseDTO updateRemise(RemiseDTO remiseDTO) throws Exception;

    /**
     * Delete a {@link RemiseDTO} object
     * @param id The id of the {@link RemiseDTO} object
     */
    void deleteRemise(Long id);

    /**
     * Check if a {@link RemiseDTO} object exists
     * @param id The id of the {@link RemiseDTO} object
     * @return True if the {@link RemiseDTO} object exists, false otherwise
     */
    boolean existsById(Long id);
	
	/**
	 * Check fields rules of a {@link RemiseDTO} object :
	 *  - All the mandatory fields should be set
	 *  - All the unique valuesControls before create/update of a {@link RemiseDTO} object
	 * @param remiseDTO The DTO object
	 */
	void checkFields(RemiseDTO remiseDTO) throws Exception;
}
