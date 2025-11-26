package net.atos.alif.repository;

import net.atos.alif.entities.SeancePersonnaliseeEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SeancePersonnaliseeRepository extends JpaRepository<SeancePersonnaliseeEntity, Long> {
}
