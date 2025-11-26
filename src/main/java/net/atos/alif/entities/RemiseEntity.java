package net.atos.alif.entities;

import javax.persistence.*;
import java.io.Serializable;
// GLOBAL_IMPORT
import java.lang.Long;
import net.atos.alif.enums.NatureRemise;
import net.atos.alif.enums.StatutRemise;
import java.util.Date;
// GLOBAL_ONE_TO_ONE_IMPORT

// GLOBAL_MANY_TO_ONE_IMPORT
import net.atos.alif.entities.InscriptionClasseEntity;
// GLOBAL_ONE_TO_MANY_IMPORT

// EXTRA IMPORTS
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * A RemiseEntity.
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "\"Remise\"")
@Inheritance(strategy = InheritanceType.JOINED)
public class RemiseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    @Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="\"ID\"")
	private Long id;

	@Enumerated(EnumType.STRING)
	@Column(name="\"NATURE_REMISE\"")
	private NatureRemise natureRemise;

	@Column(name="\"POURCENTAGE\"")
	private Float pourcentage;

	@Enumerated(EnumType.STRING)
	@Column(name="\"STATUT_REMISE\"")
	private StatutRemise statutRemise;

	@Column(name="\"DATE_SOUMISSION\"")
	private Date dateSoumission;

	@Column(name="\"DATE_VALIDATION\"")
	private Date dateValidation;

	@Column(name="\"RETROACTIVITE\"")
	private boolean retroactivite;

	@Column(name="\"COMMENTAIRES\"")
	private String commentaires;

	@Column(name="\"DATE_APPLICATION\"")
	private Date dateApplication;

	@Column(name="\"DATE_SUPPRESSION\"")
	private Date dateSuppression;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	@Column(name = "\"ID_DEMANDEUR\"")
	private Long compteUtilisateurDemandeurId;

	@Column(name = "\"ID_VALIDATEUR\"")
	private Long compteUtilisateurValidateurId;

	@JsonIgnore
	@ManyToOne
	@JoinColumn(name = "\"ID_INSCRIPTION_CLASSE\"")
	private InscriptionClasseEntity inscriptionClasseEntity;

	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	
	// GLOBAL_GETTERS_SETTERS
	
}
