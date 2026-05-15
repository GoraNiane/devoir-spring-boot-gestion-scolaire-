package sn.edu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sn.edu.isep.dbe.p6.GestionScolaire.entity.Apprenant;

import java.util.List;

@Repository
public interface ApprenantRepository extends JpaRepository<Apprenant, Integer> {

    List<Apprenant> findByNomContainingIgnoreCase(String nom);
    List<Apprenant> findByPrenomContainingIgnoreCase(String prenom);
    boolean existsByEmail(String email);
}
