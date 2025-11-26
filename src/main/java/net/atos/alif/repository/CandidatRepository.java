package net.atos.alif.repository;

import net.atos.alif.entities.CandidatEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import javax.persistence.Column;

@Repository
public interface CandidatRepository extends JpaRepository<CandidatEntity, Long> {

    @Query(
            value = "SELECT C.\"ID_PERSONNE\", P.\"NOM\", P.\"PRENOM\", P.\"ADRESSE\", " +
                    "P.\"EMAIL_PRINCIPAL\", P.\"TELEPHONE_PRINCIPAL\", P.\"SEXE\", P.\"TELEPHONE_SECONDAIRE\" " +
                    "FROM public.\"Candidat\" C " +
                    "LEFT JOIN public.\"Personne\" P ON C.\"ID_PERSONNE\" = P.\"ID\" " +
                    "WHERE C.\"ID_PERSONNE\" IS NOT NULL " +
                    "GROUP BY C.\"ID_PERSONNE\", P.\"NOM\", P.\"PRENOM\", P.\"ADRESSE\", " +
                    "P.\"EMAIL_PRINCIPAL\", P.\"TELEPHONE_PRINCIPAL\", P.\"SEXE\", P.\"TELEPHONE_SECONDAIRE\" " +
                    "ORDER BY C.\"ID_PERSONNE\" ASC",
            nativeQuery = true
    )
    Page<Object[]> findAllCandidats(Pageable pageable);


}
