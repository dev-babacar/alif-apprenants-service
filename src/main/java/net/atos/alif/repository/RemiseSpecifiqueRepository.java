package net.atos.alif.repository;

import net.atos.alif.entities.RemiseSpecifiqueEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RemiseSpecifiqueRepository extends JpaRepository<RemiseSpecifiqueEntity, Long> {
}
