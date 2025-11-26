package net.atos.alif.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

/**
 * DTO pour les candidats rejetés avec leurs détails complets
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CandidatRejeteDTO {

    private Long id;
    private String matricule;
    private String nom;
    private String prenom;
    private String sexe;
    private String telephonePrincipal;
    private String emailPrincipal;
    private String statut = "Rejeté";
    private String type = "candidat";
    private LocalDateTime dateInscription;
    private String numeroInscription;
    private LocalDateTime dateRejet;
    private Long inscriptionClasseId;
    private Long inscriptionId;

    // Constructeur pour faciliter les requêtes JPQL
    public CandidatRejeteDTO(Long id, String matricule, String nom, String prenom,
                             String sexe, String telephonePrincipal, String emailPrincipal,
                             LocalDateTime dateInscription, LocalDateTime dateRejet,
                             String numeroInscription) {
        this.id = id;
        this.matricule = matricule;
        this.nom = nom;
        this.prenom = prenom;
        this.sexe = sexe;
        this.telephonePrincipal = telephonePrincipal;
        this.emailPrincipal = emailPrincipal;
        this.dateInscription = dateInscription;
        this.dateRejet = dateRejet;
        this.numeroInscription = numeroInscription;
        this.statut = "Rejeté";
        this.type = "candidat";
    }

    /**
     * ✅ MÉTHODE UTILITAIRE : Transformer les statuts BDD vers affichage
     * Optionnelle si vous voulez gérer d'autres statuts plus tard
     */
    public static String transformerStatutPourAffichage(String statutBdd) {
        if (statutBdd == null) return "Inconnu";

        switch (statutBdd.toUpperCase().trim()) {
            case "REJETE":
                return "Rejeté";
            case "APPROUVE":
                return "Approuvé";
            case "ATTENTE_APPROBATION_N1":
            case "ATTENTE_APPROBATION_N2":
                return "En attente";
            case "ANNULE":
                return "Annulé";
            default:
                // Capitaliser la première lettre pour l'affichage
                return statutBdd.substring(0, 1).toUpperCase() +
                        statutBdd.substring(1).toLowerCase();
        }
    }
}