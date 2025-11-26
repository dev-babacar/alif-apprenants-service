package net.atos.alif.entities;

import javax.persistence.*;
import java.io.Serializable;
// GLOBAL_IMPORT
import java.util.List;
import java.util.ArrayList;
// GLOBAL_ONE_TO_ONE_IMPORT

// GLOBAL_MANY_TO_ONE_IMPORT

// GLOBAL_ONE_TO_MANY_IMPORT

// EXTRA IMPORTS

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * A CandidatEntity.
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "\"Candidat\"")
@Inheritance(strategy = InheritanceType.JOINED)
public class CandidatEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
	//@GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
	@Column(name="\"ID_PERSONNE\"")
	private Long personneId;

	@Column(name="\"ETABLISSEMENT_FREQUENTE\"")
	private String etablissementFrequente;

	@Column(name="\"DUREE_ETUDE\"")
	private String dureeEtude;

	@Column(name="\"PROFESSION\"")
	private String profession;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	@OneToMany(mappedBy = "candidatEntity", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<InscriptionEntity> inscriptionList = new ArrayList<>();

	@OneToMany(mappedBy = "candidatEntity", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<LangueCandidatEntity> langueCandidatList = new ArrayList<>();

	@OneToMany(mappedBy = "candidatEntity", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<ResultatTestEntity> resultatTestList = new ArrayList<>();

	@OneToMany(mappedBy = "candidatEntity", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<ClassePersonnaliseeCandidatEntity> classePersonnaliseeCandidatList = new ArrayList<>();

	// GLOBAL_GETTERS_SETTERS
	
}
