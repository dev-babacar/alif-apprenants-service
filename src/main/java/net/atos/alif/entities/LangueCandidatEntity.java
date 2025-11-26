package net.atos.alif.entities;

import javax.persistence.*;
import java.io.Serializable;
// GLOBAL_IMPORT
import java.lang.Long;
import net.atos.alif.enums.NiveauEcrit;
import net.atos.alif.enums.NiveauOral;
import java.util.Date;
// GLOBAL_ONE_TO_ONE_IMPORT

// GLOBAL_MANY_TO_ONE_IMPORT
import net.atos.alif.entities.LangueEntity;
import net.atos.alif.entities.CandidatEntity;
// GLOBAL_ONE_TO_MANY_IMPORT

// EXTRA IMPORTS
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * A LangueCandidatEntity.
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "\"LangueCandidat\"")
public class LangueCandidatEntity implements Serializable {
	public void setNiveauOral(NiveauOral niveauOral) {
		this.niveauOral = niveauOral;
	}

	public void setNiveauEcrit(NiveauEcrit niveauEcrit) {
		this.niveauEcrit = niveauEcrit;
	}

	public void setDateSuppression(Date dateSuppression) {
		this.dateSuppression = dateSuppression;
	}

	public void setLangueEntity(LangueEntity langueEntity) {
		this.langueEntity = langueEntity;
	}

	public void setCandidatEntity(CandidatEntity candidatEntity) {
		this.candidatEntity = candidatEntity;
	}

	public void setId(Long id) {
		this.id = id;
	}

	private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    @Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="\"ID\"")
	private Long id;

	@Enumerated(EnumType.STRING)
	@Column(name="\"NIVEAU_ECRIT\"")
	private NiveauEcrit niveauEcrit;

	@Enumerated(EnumType.STRING)
	@Column(name="\"NIVEAU_ORAL\"")
	private NiveauOral niveauOral;

	@Column(name="\"DATE_SUPPRESSION\"")
	private Date dateSuppression;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	//@JsonIgnore
	@ManyToOne
	@JoinColumn(name = "\"ID_LANGUE\"", nullable = false)
	private LangueEntity langueEntity;

	//@JsonIgnore
	@ManyToOne
	@JoinColumn(name = "\"ID_CANDIDAT\"")
	private CandidatEntity candidatEntity;

	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	
	// GLOBAL_GETTERS_SETTERS
	
}
