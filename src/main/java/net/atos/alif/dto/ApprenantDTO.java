package net.atos.alif.dto;

import lombok.AllArgsConstructor;
import lombok.experimental.SuperBuilder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
// GLOBAL_IMPORT
import net.atos.alif.clients.dto.PersonneDTO;
import net.atos.alif.enums.StatutApprenant;
import java.util.List;
import java.util.ArrayList;
import net.atos.alif.dto.CandidatDTO;

// GLOBAL_ONE_TO_ONE_IMPORT

// GLOBAL_MANY_TO_ONE_IMPORT

// GLOBAL_ONE_TO_MANY_IMPORT
import net.atos.alif.clients.dto.FactureDTO;

/**
 * A ApprenantDTO.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class ApprenantDTO extends CandidatDTO implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    private String matricule;

	private StatutApprenant statut;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	private List<FactureDTO> factureList = new ArrayList<>();

	// GLOBAL_GETTERS_SETTERS

	/**
	 * Set the parent DTO class fields PersonneDTO of the current class CandidatDTO
	 *
	 * @param candidatDTO the parent DTO class
	 **/
	public void setCandidat(CandidatDTO candidatDTO) {
		setEtablissementFrequente(candidatDTO.getEtablissementFrequente());
		setDureeEtude(candidatDTO.getDureeEtude());
		setProfession(candidatDTO.getProfession());
	}

	/**
	 * Set the parent DTO class fields PersonneDTO of the current class CandidatDTO
	 *
	 * @param personneDTO the parent DTO class
	 **/
	public void setPersonne(PersonneDTO personneDTO) {

		setPersonneId(personneDTO.getId());
		setNom(personneDTO.getNom());
		setPrenom(personneDTO.getPrenom());
		setAdresse(personneDTO.getAdresse());
		setEmailPrincipal(personneDTO.getEmailPrincipal());
		setEmailSecondaire(personneDTO.getEmailSecondaire());
		setTelephonePrincipal(personneDTO.getTelephonePrincipal());
		setTelephoneSecondaire(personneDTO.getTelephoneSecondaire());
		setDateNaissance(personneDTO.getDateNaissance());
		setNumeroWhatsapp(personneDTO.getNumeroWhatsapp());
		setSexe(personneDTO.getSexe());
		setDateSuppression(personneDTO.getDateSuppression());
	}
		
}
