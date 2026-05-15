package sn.edu.isep.dbe.p6.GestionScolaire.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sn.edu.isep.dbe.p6.GestionScolaire.entity.Departement;
import sn.edu.isep.dbe.p6.GestionScolaire.service.DepartementService;

import java.util.List;

@RestController
@RequestMapping("/api/departements")
public class DepartementController {

    @Autowired
    private DepartementService departementService;

    @GetMapping
    public List<Departement> getAll() {
        return departementService.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Departement> getById(@PathVariable Integer id) {
        return departementService.findById(id)
            .map(ResponseEntity::ok)
            .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Departement> create(@RequestBody Departement departement) {
        return ResponseEntity.ok(departementService.save(departement));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Departement> update(@PathVariable Integer id, @RequestBody Departement departement) {
        return departementService.findById(id).map(existing -> {
            departement.setId(id);
            return ResponseEntity.ok(departementService.save(departement));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        if (departementService.findById(id).isEmpty()) return ResponseEntity.notFound().build();
        departementService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
