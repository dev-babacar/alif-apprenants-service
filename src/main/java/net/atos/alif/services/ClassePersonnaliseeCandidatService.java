package net.atos.alif.services;

import net.atos.alif.dto.ClassePersonnaliseeCandidatDTO;

import java.util.List;
import java.lang.Exception;

/**
 * Service for managing {@link ClassePersonnaliseeCandidatDTO} objects.
 */
public interface ClassePersonnaliseeCandidatService {

    /**
     * Save a {@link ClassePersonnaliseeCandidatDTO} object
     * @param classePersonnaliseeCandidatDTO The DTO object
     * @return  The stored {@link ClassePersonnaliseeCandidatDTO} object
	 */
    ClassePersonnaliseeCandidatDTO createClassePersonnaliseeCandidat(ClassePersonnaliseeCandidatDTO classePersonnaliseeCandidatDTO) throws Exception;

    /**
     * Find By id a {@link ClassePersonnaliseeCandidatDTO} object by its id
     * @param id The id of the {@link ClassePersonnaliseeCandidatDTO} object
     * @return The found {@link ClassePersonnaliseeCandidatDTO} object
     */
    ClassePersonnaliseeCandidatDTO findClassePersonnaliseeCandidatById(Long id);

    /**
     * Find all {@link ClassePersonnaliseeCandidatDTO} objects
     * @return The list of {@link ClassePersonnaliseeCandidatDTO} objects
     */
    List<ClassePersonnaliseeCandidatDTO> findAllClassePersonnaliseeCandidats();

    /**
     * Update a {@link ClassePersonnaliseeCandidatDTO} object
     * @param classePersonnaliseeCandidatDTO The {@link ClassePersonnaliseeCandidatDTO} object
     * @return The updated {@link ClassePersonnaliseeCandidatDTO} object
     */
    ClassePersonnaliseeCandidatDTO updateClassePersonnaliseeCandidat(ClassePersonnaliseeCandidatDTO classePersonnaliseeCandidatDTO) throws Exception;

    /**
     * Delete a {@link ClassePersonnaliseeCandidatDTO} object
     * @param id The id of the {@link ClassePersonnaliseeCandidatDTO} object
     */
    void deleteClassePersonnaliseeCandidat(Long id);

    /**
     * Check if a {@link ClassePersonnaliseeCandidatDTO} object exists
     * @param id The id of the {@link ClassePersonnaliseeCandidatDTO} object
     * @return True if the {@link ClassePersonnaliseeCandidatDTO} object exists, false otherwise
     */
    boolean existsById(Long id);
	
	/**
	 * Check fields rules of a {@link ClassePersonnaliseeCandidatDTO} object :
	 *  - All the mandatory fields should be set
	 *  - All the unique valuesControls before create/update of a {@link ClassePersonnaliseeCandidatDTO} object
	 * @param classePersonnaliseeCandidatDTO The DTO object
	 */
	void checkFields(ClassePersonnaliseeCandidatDTO classePersonnaliseeCandidatDTO) throws Exception;


    List<ClassePersonnaliseeCandidatDTO> getClassesPersonnaliseesByPersonne(Long personneId);

}
