package net.atos.alif.repository;

import net.atos.alif.entities.InscriptionEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface InscriptionRepository extends JpaRepository<InscriptionEntity, Long> {

  //  Page<Object[]> findAllInscriptions(Pageable pageable);
}
