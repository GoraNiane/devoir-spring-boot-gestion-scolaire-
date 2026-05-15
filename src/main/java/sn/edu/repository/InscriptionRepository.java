package sn.edu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sn.edu.isep.dbe.p6.GestionScolaire.entity.Inscription;

import java.util.List;

@Repository
public interface InscriptionRepository extends JpaRepository<Inscription, Integer> {

    List<Inscription> findByApprenantId(Integer apprenantId);
    List<Inscription> findByDepartementId(Integer departementId);
    List<Inscription> findByAnneeAcademique(String anneeAcademique);
    boolean existsByApprenantIdAndDepartementIdAndAnneeAcademique(
        Integer apprenantId, Integer departementId, String anneeAcademique);
}
