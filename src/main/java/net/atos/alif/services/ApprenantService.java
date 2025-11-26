package net.atos.alif.services;

import net.atos.alif.dto.ApprenantDTO;
import net.atos.alif.dto.CandidatDTO;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.lang.Exception;

/**
 * Service for managing {@link ApprenantDTO} objects.
 */
public interface ApprenantService {

    /**
     * Save a {@link ApprenantDTO} object
     * @param apprenantDTO The DTO object
     * @return  The stored {@link ApprenantDTO} object
	 */
    ApprenantDTO createApprenant(ApprenantDTO apprenantDTO) throws Exception;

    /**
     * Find By id a {@link ApprenantDTO} object by its id
     * @param id The id of the {@link ApprenantDTO} object
     * @return The found {@link ApprenantDTO} object
     */
    ApprenantDTO findApprenantById(Long id);

    /**
     * Find all {@link ApprenantDTO} objects
     * @return The list of {@link ApprenantDTO} objects
     */
    List<ApprenantDTO> findAllApprenants();

    /**
     * Update a {@link ApprenantDTO} object
     * @param apprenantDTO The {@link ApprenantDTO} object
     * @return The updated {@link ApprenantDTO} object
     */
    ApprenantDTO updateApprenant(ApprenantDTO apprenantDTO) throws Exception;

    /**
     * Delete a {@link ApprenantDTO} object
     * @param id The id of the {@link ApprenantDTO} object
     */
    void deleteApprenant(Long id);

    /**
     * Check if a {@link ApprenantDTO} object exists
     * @param id The id of the {@link ApprenantDTO} object
     * @return True if the {@link ApprenantDTO} object exists, false otherwise
     */
    boolean existsById(Long id);
	
	/**
	 * Check fields rules of a {@link ApprenantDTO} object :
	 *  - All the mandatory fields should be set
	 *  - All the unique valuesControls before create/update of a {@link ApprenantDTO} object
	 * @param apprenantDTO The DTO object
	 */
	void checkFields(ApprenantDTO apprenantDTO) throws Exception;

    // Start user code

    ApprenantDTO findApprenantByMatricule(String id);

    /**
     * Find all {@link ApprenantDTO} objects with pagination support.
     *
     * @param pageable Pagination information.
     * @return A page of {@link ApprenantDTO} objects.
     */
    Page<ApprenantDTO> findAllApprenantsPageable(Pageable pageable);


    // End user code
}
