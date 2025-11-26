package net.atos.alif.services;

import net.atos.alif.dto.LangueDTO;

import java.util.List;
import java.lang.Exception;

/**
 * Service for managing {@link LangueDTO} objects.
 */
public interface LangueService {

    /**
     * Save a {@link LangueDTO} object
     * @param langueDTO The DTO object
     * @return  The stored {@link LangueDTO} object
	 */
    LangueDTO createLangue(LangueDTO langueDTO) throws Exception;

    /**
     * Find By id a {@link LangueDTO} object by its id
     * @param id The id of the {@link LangueDTO} object
     * @return The found {@link LangueDTO} object
     */
    LangueDTO findLangueById(Long id);

    /**
     * Find all {@link LangueDTO} objects
     * @return The list of {@link LangueDTO} objects
     */
    List<LangueDTO> findAllLangues();

    /**
     * Update a {@link LangueDTO} object
     * @param langueDTO The {@link LangueDTO} object
     * @return The updated {@link LangueDTO} object
     */
    LangueDTO updateLangue(LangueDTO langueDTO) throws Exception;

    /**
     * Delete a {@link LangueDTO} object
     * @param id The id of the {@link LangueDTO} object
     */
    void deleteLangue(Long id);

    /**
     * Check if a {@link LangueDTO} object exists
     * @param id The id of the {@link LangueDTO} object
     * @return True if the {@link LangueDTO} object exists, false otherwise
     */
    boolean existsById(Long id);
	
	/**
	 * Check fields rules of a {@link LangueDTO} object :
	 *  - All the mandatory fields should be set
	 *  - All the unique valuesControls before create/update of a {@link LangueDTO} object
	 * @param langueDTO The DTO object
	 */
	void checkFields(LangueDTO langueDTO) throws Exception;
}
