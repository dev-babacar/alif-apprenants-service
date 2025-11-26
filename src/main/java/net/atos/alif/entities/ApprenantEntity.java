package net.atos.alif.entities;

import javax.persistence.*;
import java.io.Serializable;
// GLOBAL_IMPORT
import net.atos.alif.enums.StatutApprenant;
import java.util.List;
import java.util.ArrayList;
import net.atos.alif.entities.CandidatEntity;
// GLOBAL_ONE_TO_ONE_IMPORT

// GLOBAL_MANY_TO_ONE_IMPORT

// GLOBAL_ONE_TO_MANY_IMPORT

// EXTRA IMPORTS
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * A ApprenantEntity.
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "\"Apprenant\"")
@PrimaryKeyJoinColumn(name = "\"ID_PERSONNE\"")
public class ApprenantEntity extends CandidatEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    @Column(name="\"MATRICULE\"")
	private String matricule;

	@Enumerated(EnumType.STRING)
	@Column(name="\"STATUT\"")
	private StatutApprenant statut;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	
	// GLOBAL_GETTERS_SETTERS
	
}
