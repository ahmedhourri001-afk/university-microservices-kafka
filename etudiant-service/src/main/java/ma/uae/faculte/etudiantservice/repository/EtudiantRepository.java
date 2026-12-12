package ma.uae.faculte.etudiantservice.repository;

import ma.uae.faculte.etudiantservice.entity.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {

    boolean existsByCne(String cne);

    boolean existsByCneAndIdNot(String cne, Long id);
}