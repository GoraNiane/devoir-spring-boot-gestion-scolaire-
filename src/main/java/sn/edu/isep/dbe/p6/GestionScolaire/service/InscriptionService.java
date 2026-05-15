package sn.edu.isep.dbe.p6.GestionScolaire.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import sn.edu.isep.dbe.p6.GestionScolaire.Dto.InscriptionRequestDto;
import sn.edu.isep.dbe.p6.GestionScolaire.entity.Apprenant;
import sn.edu.isep.dbe.p6.GestionScolaire.entity.Departement;
import sn.edu.isep.dbe.p6.GestionScolaire.entity.Inscription;
import sn.edu.repository.ApprenantRepository;
import sn.edu.repository.DepartementRepository;
import sn.edu.repository.InscriptionRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class InscriptionService {

    @Autowired
    private InscriptionRepository inscriptionRepository;
    @Autowired
    private ApprenantRepository apprenantRepository;
    @Autowired
    private DepartementRepository departementRepository;

    public List<Inscription> findAll() {
        return inscriptionRepository.findAll();
    }

    public Optional<Inscription> findById(Integer id) {
        return inscriptionRepository.findById(id);
    }

    public Inscription inscrire(InscriptionRequestDto dto) {
        Apprenant apprenant = apprenantRepository.findById(dto.getApprenantId())
            .orElseThrow(() -> new RuntimeException("Apprenant not found: " + dto.getApprenantId()));

        Departement departement = departementRepository.findById(dto.getDepartementId())
            .orElseThrow(() -> new RuntimeException("Department not found: " + dto.getDepartementId()));

        boolean dejaInscrit = inscriptionRepository.existsByApprenantIdAndDepartementIdAndAnneeAcademique(
            dto.getApprenantId(), dto.getDepartementId(), dto.getAnneeAcademique());

        if (dejaInscrit) {
            throw new RuntimeException("Student already enrolled in this department for this year.");
        }

        Inscription insc = new Inscription();
        insc.setApprenant(apprenant);
        insc.setDepartement(departement);
        insc.setAnneeAcademique(dto.getAnneeAcademique());
        insc.setDateInscription(dto.getDateInscription() != null ? dto.getDateInscription() : LocalDate.now());
        insc.setStatut(dto.getStatut() != null ? dto.getStatut() : "EN_COURS");

        return inscriptionRepository.save(insc);
    }

    public void deleteById(Integer id) {
        inscriptionRepository.deleteById(id);
    }

    public List<Inscription> findByApprenant(Integer apprenantId) {
        return inscriptionRepository.findByApprenantId(apprenantId);
    }

    public List<Inscription> findByDepartement(Integer departementId) {
        return inscriptionRepository.findByDepartementId(departementId);
    }
}
