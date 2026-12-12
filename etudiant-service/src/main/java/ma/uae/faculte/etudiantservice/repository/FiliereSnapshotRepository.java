package ma.uae.faculte.etudiantservice.repository;

import ma.uae.faculte.etudiantservice.entity.FiliereSnapshot;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FiliereSnapshotRepository
        extends JpaRepository<FiliereSnapshot, Long> {
}