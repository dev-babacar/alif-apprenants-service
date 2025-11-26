package net.atos.alif.repository;

import net.atos.alif.entities.InscriptionClasseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InscriptionClasseRepository extends JpaRepository<InscriptionClasseEntity, Long> {

    /**
     * Trouve les InscriptionClasse par statut
     */
    @Query(value = "SELECT * FROM public.\"InscriptionClasse\" WHERE \"STATUT\" = :statut", nativeQuery = true)
    List<InscriptionClasseEntity> findByStatut(@Param("statut") String statut);

    /**
     * ✅ REQUÊTE CORRECTE - Candidats rejetés avec jointure sur 4 tables
     */
    @Query(value =
            "SELECT " +
                    "p.\"ID\" as id, " +
                    "CONCAT('CAND-', p.\"ID\") as matricule, " +
                    "p.\"NOM\" as nom, " +
                    "p.\"PRENOM\" as prenom, " +
                    "p.\"SEXE\" as sexe, " +
                    "p.\"TELEPHONE_PRINCIPAL\" as telephone_principal, " +
                    "p.\"EMAIL_PRINCIPAL\" as email_principal, " +
                    "i.\"DATE_INSCRIPTION\" as date_inscription, " +
                    "ic.\"DATE_SUPPRESSION\" as date_suppression, " +
                    "CONCAT('REJ-', ic.\"ID\") as numero_inscription, " +
                    "ic.\"ID\" as inscription_classe_id, " +
                    "i.\"ID\" as inscription_id " +
                    "FROM public.\"InscriptionClasse\" ic " +
                    "JOIN public.\"Inscription\" i ON ic.\"ID_INSCRIPTION\" = i.\"ID\" " +
                    "JOIN public.\"Candidat\" c ON i.\"ID_CANDIDAT\" = c.\"ID_PERSONNE\" " +
                    "JOIN public.\"Personne\" p ON c.\"ID_PERSONNE\" = p.\"ID\" " +
                    "WHERE ic.\"STATUT\" = 'REJETE' " +
                    "ORDER BY ic.\"DATE_SUPPRESSION\" DESC",
            nativeQuery = true)
    List<Object[]> findCandidatsRejetes();

    /**
     * ✅ REQUÊTE GÉNÉRIQUE - Candidats par statut avec jointure sur 4 tables
     */
    @Query(value =
            "SELECT " +
                    "p.\"ID\" as id, " +
                    "CONCAT('CAND-', p.\"ID\") as matricule, " +
                    "p.\"NOM\" as nom, " +
                    "p.\"PRENOM\" as prenom, " +
                    "p.\"SEXE\" as sexe, " +
                    "p.\"TELEPHONE_PRINCIPAL\" as telephone_principal, " +
                    "p.\"EMAIL_PRINCIPAL\" as email_principal, " +
                    "i.\"DATE_INSCRIPTION\" as date_inscription, " +
                    "ic.\"DATE_SUPPRESSION\" as date_suppression, " +
                    "CONCAT(:prefixe, '-', ic.\"ID\") as numero_inscription, " +
                    "ic.\"ID\" as inscription_classe_id, " +
                    "i.\"ID\" as inscription_id, " +
                    "ic.\"STATUT\" as statut_bdd " +
                    "FROM public.\"InscriptionClasse\" ic " +
                    "JOIN public.\"Inscription\" i ON ic.\"ID_INSCRIPTION\" = i.\"ID\" " +
                    "JOIN public.\"Candidat\" c ON i.\"ID_CANDIDAT\" = c.\"ID_PERSONNE\" " +
                    "JOIN public.\"Personne\" p ON c.\"ID_PERSONNE\" = p.\"ID\" " +
                    "WHERE ic.\"STATUT\" = :statut " +
                    "ORDER BY ic.\"DATE_SUPPRESSION\" DESC",
            nativeQuery = true)
    List<Object[]> findCandidatsParStatut(@Param("statut") String statut, @Param("prefixe") String prefixe);

}
