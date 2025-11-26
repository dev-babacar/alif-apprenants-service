package net.atos.alif.repository;

import net.atos.alif.entities.LangueEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LangueRepository extends JpaRepository<LangueEntity, Long> {
}
