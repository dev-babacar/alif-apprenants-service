package net.atos.alif.services;

import net.atos.alif.dto.CandidatRejeteDTO;
import net.atos.alif.dto.InscriptionClasseDTO;

import java.time.LocalDateTime;
import java.util.List;
import java.lang.Exception;

/**
 * Service for managing {@link InscriptionClasseDTO} objects.
 */
public interface InscriptionClasseService {

    /**
     * Save a {@link InscriptionClasseDTO} object
     * @param inscriptionClasseDTO The DTO object
     * @return  The stored {@link InscriptionClasseDTO} object
	 */
    InscriptionClasseDTO createInscriptionClasse(InscriptionClasseDTO inscriptionClasseDTO) throws Exception;

    /**
     * Find By id a {@link InscriptionClasseDTO} object by its id
     * @param id The id of the {@link InscriptionClasseDTO} object
     * @return The found {@link InscriptionClasseDTO} object
     */
    InscriptionClasseDTO findInscriptionClasseById(Long id);

    /**
     * Find all {@link InscriptionClasseDTO} objects
     * @return The list of {@link InscriptionClasseDTO} objects
     */
    List<InscriptionClasseDTO> findAllInscriptionClasses();

    /**
     * Update a {@link InscriptionClasseDTO} object
     * @param inscriptionClasseDTO The {@link InscriptionClasseDTO} object
     * @return The updated {@link InscriptionClasseDTO} object
     */
    InscriptionClasseDTO updateInscriptionClasse(InscriptionClasseDTO inscriptionClasseDTO) throws Exception;

    /**
     * Delete a {@link InscriptionClasseDTO} object
     * @param id The id of the {@link InscriptionClasseDTO} object
     */
    void deleteInscriptionClasse(Long id);

    /**
     * Check if a {@link InscriptionClasseDTO} object exists
     * @param id The id of the {@link InscriptionClasseDTO} object
     * @return True if the {@link InscriptionClasseDTO} object exists, false otherwise
     */
    boolean existsById(Long id);
	
	/**
	 * Check fields rules of a {@link InscriptionClasseDTO} object :
	 *  - All the mandatory fields should be set
	 *  - All the unique valuesControls before create/update of a {@link InscriptionClasseDTO} object
	 * @param inscriptionClasseDTO The DTO object
	 */
	void checkFields(InscriptionClasseDTO inscriptionClasseDTO) throws Exception;

    /**
     * Récupère la liste des candidats rejetés avec leurs détails complets
     * @return Liste des candidats rejetés
     */
    List<CandidatRejeteDTO> getCandidatsRejetes();

    /**
     * Récupère les candidats par statut avec détails
     * @param statut Le statut recherché (ex: "REJETE", "APPROUVE")
     * @return Liste des candidats avec le statut donné
     */
    List<CandidatRejeteDTO> getCandidatsParStatut(String statut);

    List<CandidatRejeteDTO> getCandidatsRejetesAvecRequeteSQL(String statut);

    Long convertToLong(Object value);

    LocalDateTime convertToLocalDateTime(Object value);

    String determinerPrefixeStatut(String statut);



}
