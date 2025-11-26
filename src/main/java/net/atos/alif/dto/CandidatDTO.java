package net.atos.alif.dto;

import lombok.AllArgsConstructor;
import lombok.experimental.SuperBuilder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
// GLOBAL_IMPORT
import java.util.List;
import java.util.ArrayList;
import net.atos.alif.clients.dto.PersonneDTO;
// GLOBAL_ONE_TO_ONE_IMPORT

// GLOBAL_MANY_TO_ONE_IMPORT

// GLOBAL_ONE_TO_MANY_IMPORT
import net.atos.alif.dto.InscriptionDTO;
import net.atos.alif.dto.LangueCandidatDTO;
import net.atos.alif.dto.ResultatTestDTO;
import net.atos.alif.dto.ClassePersonnaliseeCandidatDTO;

/**
 * A CandidatDTO.
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@SuperBuilder
public class CandidatDTO extends PersonneDTO implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    private String etablissementFrequente;

	private String dureeEtude;

	private String profession;

	private Long personneId;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	private List<InscriptionDTO> inscriptionList = new ArrayList<>();

	private List<LangueCandidatDTO> langueCandidatList = new ArrayList<>();

	private List<ResultatTestDTO> resultatTestList = new ArrayList<>();

	private List<ClassePersonnaliseeCandidatDTO> classePersonnaliseeCandidatList = new ArrayList<>();

	// GLOBAL_GETTERS_SETTERS

	private ApprenantDTO apprenant; //ajout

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
