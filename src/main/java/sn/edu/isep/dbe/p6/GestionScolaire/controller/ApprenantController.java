package sn.edu.isep.dbe.p6.GestionScolaire.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.edu.isep.dbe.p6.GestionScolaire.entity.Apprenant;
import sn.edu.isep.dbe.p6.GestionScolaire.service.ApprenantService;

import java.util.List;

@RestController
@RequestMapping("/api/apprenants")
public class ApprenantController {

    @Autowired
    private ApprenantService apprenantService;

    @GetMapping
    public List<Apprenant> getAll() {
        return apprenantService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Apprenant> getById(@PathVariable Integer id) {
        return apprenantService.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Apprenant> create(@RequestBody Apprenant apprenant) {
        return ResponseEntity.ok(apprenantService.save(apprenant));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Apprenant> update(@PathVariable Integer id, @RequestBody Apprenant apprenant) {
        return apprenantService.findById(id).map(existing -> {
            apprenant.setId(id);
            return ResponseEntity.ok(apprenantService.save(apprenant));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (apprenantService.findById(id).isEmpty()) return ResponseEntity.notFound().build();
        apprenantService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/search")
    public List<Apprenant> searchByNom(@RequestParam String nom) {
        return apprenantService.findByNom(nom);
    }
}
