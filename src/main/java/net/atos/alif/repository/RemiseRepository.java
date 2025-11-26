package net.atos.alif.repository;

import net.atos.alif.entities.RemiseEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RemiseRepository extends JpaRepository<RemiseEntity, Long> {
}
