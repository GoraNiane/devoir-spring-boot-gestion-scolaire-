package sn.edu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sn.edu.isep.dbe.p6.GestionScolaire.entity.Departement;

import java.util.Optional;

@Repository
public interface DepartementRepository extends JpaRepository<Departement, Integer> {

    Optional<Departement> findByCode(String code);
    boolean existsByCode(String code);
}
