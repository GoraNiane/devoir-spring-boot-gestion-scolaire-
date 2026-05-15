package sn.edu.isep.dbe.p6.GestionScolaire.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sn.edu.isep.dbe.p6.GestionScolaire.entity.Departement;
import sn.edu.repository.DepartementRepository;

import java.util.List;
import java.util.Optional;

@Service
public class DepartementService {

    @Autowired
    private DepartementRepository departementRepository;

    public List<Departement> findAll() {
        return departementRepository.findAll();
    }

    public Optional<Departement> findById(Integer id) {
        return departementRepository.findById(id);
    }

    public Departement save(Departement departement) {
        return departementRepository.save(departement);
    }

    public void deleteById(Integer id) {
        departementRepository.deleteById(id);
    }

    public Optional<Departement> findByCode(String code) {
        return departementRepository.findByCode(code);
    }
}
