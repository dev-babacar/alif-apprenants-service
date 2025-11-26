package net.atos.alif.entities;

import javax.persistence.*;
import java.io.Serializable;
// GLOBAL_IMPORT
import java.lang.Long;
import net.atos.alif.enums.StatutClassePersonnalisee;
import net.atos.alif.clients.enums.ModeClasse;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;
// GLOBAL_ONE_TO_ONE_IMPORT
import net.atos.alif.entities.SeancePersonnaliseeEntity;
// GLOBAL_MANY_TO_ONE_IMPORT

// GLOBAL_ONE_TO_MANY_IMPORT
import net.atos.alif.entities.ClassePersonnaliseeCandidatEntity;
// EXTRA IMPORTS
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * A ClassePersonnaliseeEntity.
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "\"ClassePersonnalisee\"")
public class ClassePersonnaliseeEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    @Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="\"ID\"")
	private Long id;

	@Enumerated(EnumType.STRING)
	@Column(name="\"STATUT\"")
	private StatutClassePersonnalisee statut;

	@Enumerated(EnumType.STRING)
	@Column(name="\"MODE\"")
	private ModeClasse mode;

	@Column(name="\"DATE_SUPPRESSION\"")
	private Date dateSuppression;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	@OneToOne(mappedBy = "classePersonnaliseeEntity")
	private SeancePersonnaliseeEntity seancePersonnaliseeEntity;

	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	@Column(name = "\"ID_NIVEAU\"")
	private Long niveauId;

	@Column(name = "\"ID_FORMATEUR\"")
	private Long formateurId;

	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	@OneToMany(mappedBy = "classePersonnaliseeEntity", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<ClassePersonnaliseeCandidatEntity> classePersonnaliseeCandidatList = new ArrayList<>();

	// GLOBAL_GETTERS_SETTERS
	
}
