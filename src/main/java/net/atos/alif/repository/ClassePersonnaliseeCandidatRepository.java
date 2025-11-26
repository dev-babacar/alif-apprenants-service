package net.atos.alif.repository;

import net.atos.alif.entities.ClassePersonnaliseeCandidatEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ClassePersonnaliseeCandidatRepository extends JpaRepository<ClassePersonnaliseeCandidatEntity, Long> {
    @Query("SELECT c FROM ClassePersonnaliseeCandidatEntity c WHERE c.candidatEntity.personneId = :personneId AND c.dateSuppression IS NULL")
    List<ClassePersonnaliseeCandidatEntity> findByCandidatEntityAndDateSuppressionIsNull(Long personneId);
}
