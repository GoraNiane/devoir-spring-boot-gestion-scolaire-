package sn.edu.isep.dbe.p6.GestionScolaire.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sn.edu.isep.dbe.p6.GestionScolaire.entity.Apprenant;
import sn.edu.repository.ApprenantRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ApprenantService {

    @Autowired
    private ApprenantRepository apprenantRepository;

    public List<Apprenant> findAll() {
        return apprenantRepository.findAll();
    }

    public Optional<Apprenant> findById(Integer id) {
        return apprenantRepository.findById(id);
    }

    public Apprenant save(Apprenant apprenant) {
        return apprenantRepository.save(apprenant);
    }

    public void deleteById(Integer id) {
        apprenantRepository.deleteById(id);
    }

    public List<Apprenant> findByNom(String nom) {
        return apprenantRepository.findByNomContainingIgnoreCase(nom);
    }

    public boolean existsByEmail(String email) {
        return apprenantRepository.existsByEmail(email);
    }
}
