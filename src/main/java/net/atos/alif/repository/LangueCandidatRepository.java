package net.atos.alif.repository;

import net.atos.alif.entities.LangueCandidatEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LangueCandidatRepository extends JpaRepository<LangueCandidatEntity, Long> {
}
