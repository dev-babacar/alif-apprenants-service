package net.atos.alif.entities;

import javax.persistence.*;
import java.io.Serializable;
// GLOBAL_IMPORT
import java.lang.Long;
import net.atos.alif.enums.StatutInscriptionClasse;
import java.util.Date;
import java.util.List;
import java.util.ArrayList;
// GLOBAL_ONE_TO_ONE_IMPORT

// GLOBAL_MANY_TO_ONE_IMPORT
import net.atos.alif.entities.InscriptionEntity;
// GLOBAL_ONE_TO_MANY_IMPORT
import net.atos.alif.entities.RemiseEntity;
// EXTRA IMPORTS
import com.fasterxml.jackson.annotation.JsonIgnore;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Getter;
import lombok.Setter;

/**
 * A InscriptionClasseEntity.
 */
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "\"InscriptionClasse\"")
public class InscriptionClasseEntity implements Serializable {

    private static final long serialVersionUID = 1L;

	// GLOBAL_PRIVATE_FIELDS
    @Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="\"ID\"")
	private Long id;

	@Enumerated(EnumType.STRING)
	@Column(name="\"STATUT\"")
	private StatutInscriptionClasse statut;

	@Column(name="\"DATE_SUPPRESSION\"")
	private Date dateSuppression;

	// GLOBAL_PRIVATE_ONE_TO_ONE_FIELDS
	
	// GLOBAL_PRIVATE_MANY_TO_ONE_FIELDS
	@Column(name = "\"ID_CLASSE\"")
	private Long classeId;

	@JsonIgnore
	@ManyToOne
	@JoinColumn(name = "\"ID_INSCRIPTION\"")
	private InscriptionEntity inscriptionEntity;

	// GLOBAL_PRIVATE_ONE_TO_MANY_FIELDS
	@OneToMany(mappedBy = "inscriptionClasseEntity", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private List<RemiseEntity> remiseList = new ArrayList<>();

	// GLOBAL_GETTERS_SETTERS
	
}
