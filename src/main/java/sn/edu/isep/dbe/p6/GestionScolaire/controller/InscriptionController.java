package sn.edu.isep.dbe.p6.GestionScolaire.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.edu.isep.dbe.p6.GestionScolaire.Dto.InscriptionRequestDto;
import sn.edu.isep.dbe.p6.GestionScolaire.entity.Inscription;
import sn.edu.isep.dbe.p6.GestionScolaire.service.InscriptionService;

import java.util.List;

@RestController
@RequestMapping("/api/inscriptions")
public class InscriptionController {

    @Autowired
    private InscriptionService inscriptionService;

    @GetMapping
    public List<Inscription> getAll() {
        return inscriptionService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Inscription> getById(@PathVariable Integer id) {
        return inscriptionService.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> inscrire(@RequestBody InscriptionRequestDto dto) {
        try {
            Inscription insc = inscriptionService.inscrire(dto);
            return ResponseEntity.ok(insc);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (inscriptionService.findById(id).isEmpty()) return ResponseEntity.notFound().build();
        inscriptionService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/apprenant/{apprenantId}")
    public List<Inscription> getByApprenant(@PathVariable Integer apprenantId) {
        return inscriptionService.findByApprenant(apprenantId);
    }

    @GetMapping("/departement/{departementId}")
    public List<Inscription> getByDepartement(@PathVariable Integer departementId) {
        return inscriptionService.findByDepartement(departementId);
    }
}
