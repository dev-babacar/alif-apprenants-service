package net.atos.alif.services;

import net.atos.alif.dto.ClassePersonnaliseeDTO;

import java.util.List;
import java.lang.Exception;

/**
 * Service for managing {@link ClassePersonnaliseeDTO} objects.
 */
public interface ClassePersonnaliseeService {

    /**
     * Save a {@link ClassePersonnaliseeDTO} object
     * @param classePersonnaliseeDTO The DTO object
     * @return  The stored {@link ClassePersonnaliseeDTO} object
	 */
    ClassePersonnaliseeDTO createClassePersonnalisee(ClassePersonnaliseeDTO classePersonnaliseeDTO) throws Exception;

    /**
     * Find By id a {@link ClassePersonnaliseeDTO} object by its id
     * @param id The id of the {@link ClassePersonnaliseeDTO} object
     * @return The found {@link ClassePersonnaliseeDTO} object
     */
    ClassePersonnaliseeDTO findClassePersonnaliseeById(Long id);

    /**
     * Find all {@link ClassePersonnaliseeDTO} objects
     * @return The list of {@link ClassePersonnaliseeDTO} objects
     */
    List<ClassePersonnaliseeDTO> findAllClassePersonnalisees();

    /**
     * Update a {@link ClassePersonnaliseeDTO} object
     * @param classePersonnaliseeDTO The {@link ClassePersonnaliseeDTO} object
     * @return The updated {@link ClassePersonnaliseeDTO} object
     */
    ClassePersonnaliseeDTO updateClassePersonnalisee(ClassePersonnaliseeDTO classePersonnaliseeDTO) throws Exception;

    /**
     * Delete a {@link ClassePersonnaliseeDTO} object
     * @param id The id of the {@link ClassePersonnaliseeDTO} object
     */
    void deleteClassePersonnalisee(Long id);

    /**
     * Check if a {@link ClassePersonnaliseeDTO} object exists
     * @param id The id of the {@link ClassePersonnaliseeDTO} object
     * @return True if the {@link ClassePersonnaliseeDTO} object exists, false otherwise
     */
    boolean existsById(Long id);
	
	/**
	 * Check fields rules of a {@link ClassePersonnaliseeDTO} object :
	 *  - All the mandatory fields should be set
	 *  - All the unique valuesControls before create/update of a {@link ClassePersonnaliseeDTO} object
	 * @param classePersonnaliseeDTO The DTO object
	 */
	void checkFields(ClassePersonnaliseeDTO classePersonnaliseeDTO) throws Exception;
}
