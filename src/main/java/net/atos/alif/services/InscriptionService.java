package net.atos.alif.services;

import net.atos.alif.dto.InscriptionDTO;

import java.util.List;
import java.lang.Exception;

/**
 * Service for managing {@link InscriptionDTO} objects.
 */
public interface InscriptionService {

    /**
     * Save a {@link InscriptionDTO} object
     * @param inscriptionDTO The DTO object
     * @return  The stored {@link InscriptionDTO} object
	 */
    InscriptionDTO createInscription(InscriptionDTO inscriptionDTO) throws Exception;

    /**
     * Find By id a {@link InscriptionDTO} object by its id
     * @param id The id of the {@link InscriptionDTO} object
     * @return The found {@link InscriptionDTO} object
     */
    InscriptionDTO findInscriptionById(Long id);

    /**
     * Find all {@link InscriptionDTO} objects
     * @return The list of {@link InscriptionDTO} objects
     */
    List<InscriptionDTO> findAllInscriptions();

    /**
     * Update a {@link InscriptionDTO} object
     * @param inscriptionDTO The {@link InscriptionDTO} object
     * @return The updated {@link InscriptionDTO} object
     */
    InscriptionDTO updateInscription(InscriptionDTO inscriptionDTO) throws Exception;

    /**
     * Delete a {@link InscriptionDTO} object
     * @param id The id of the {@link InscriptionDTO} object
     */
    void deleteInscription(Long id);

    /**
     * Check if a {@link InscriptionDTO} object exists
     * @param id The id of the {@link InscriptionDTO} object
     * @return True if the {@link InscriptionDTO} object exists, false otherwise
     */
    boolean existsById(Long id);
	
	/**
	 * Check fields rules of a {@link InscriptionDTO} object :
	 *  - All the mandatory fields should be set
	 *  - All the unique valuesControls before create/update of a {@link InscriptionDTO} object
	 * @param inscriptionDTO The DTO object
	 */
	void checkFields(InscriptionDTO inscriptionDTO) throws Exception;
}
