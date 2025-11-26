package net.atos.alif.repository;

import net.atos.alif.entities.ResultatTestEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ResultatTestRepository extends JpaRepository<ResultatTestEntity, Long> {
}
