package net.atos.alif.repository;

import net.atos.alif.entities.ApprenantEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

@Repository
public interface ApprenantRepository extends JpaRepository<ApprenantEntity, Long> {

    ApprenantEntity findByMatriculeIgnoreCase(String matricule);

    @Query(
            value = "SELECT A.\"MATRICULE\", " +
                    "P.\"NOM\", " +
                    "P.\"PRENOM\", " +
                    "P.\"ADRESSE\", " +
                    "P.\"EMAIL_PRINCIPAL\", " +
                    "P.\"TELEPHONE_PRINCIPAL\", " +
                    "P.\"SEXE\", " +
                    "P.\"TELEPHONE_SECONDAIRE\" " +
                    "FROM public.\"Apprenant\" A " +
                    "LEFT JOIN public.\"Candidat\" C ON A.\"ID_PERSONNE\" = C.\"ID_PERSONNE\" " +
                    "LEFT JOIN public.\"Personne\" P ON C.\"ID_PERSONNE\" = P.\"ID\" " +
                    "WHERE P.\"ID\" IS NOT NULL " +
                    "GROUP BY A.\"MATRICULE\", " +
                    "P.\"ID\", " +  // Ajout de P."ID" dans GROUP BY
                    "P.\"NOM\", " +
                    "P.\"PRENOM\", " +
                    "P.\"ADRESSE\", " +
                    "P.\"EMAIL_PRINCIPAL\", " +
                    "P.\"TELEPHONE_PRINCIPAL\", " +
                    "P.\"SEXE\", " +
                    "P.\"TELEPHONE_SECONDAIRE\" " +
                    "ORDER BY P.\"ID\" ASC",
            countQuery = "SELECT COUNT(*) FROM (SELECT A.\"MATRICULE\" " +
                    "FROM public.\"Apprenant\" A " +
                    "LEFT JOIN public.\"Candidat\" C ON A.\"ID_PERSONNE\" = C.\"ID_PERSONNE\" " +
                    "LEFT JOIN public.\"Personne\" P ON C.\"ID_PERSONNE\" = P.\"ID\" " +
                    "WHERE P.\"ID\" IS NOT NULL " +
                    "GROUP BY A.\"MATRICULE\", " +
                    "P.\"ID\", " +
                    "P.\"NOM\", " +
                    "P.\"PRENOM\", " +
                    "P.\"ADRESSE\", " +
                    "P.\"EMAIL_PRINCIPAL\", " +
                    "P.\"TELEPHONE_PRINCIPAL\", " +
                    "P.\"SEXE\", " +
                    "P.\"TELEPHONE_SECONDAIRE\") AS count_query",
            nativeQuery = true
    )
    Page<Object[]> findAllApprenants(Pageable pageable);

}
