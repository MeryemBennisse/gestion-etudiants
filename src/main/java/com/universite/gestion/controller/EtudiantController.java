package com.universite.gestion.controller;

import com.universite.gestion.model.Etudiant;
import com.universite.gestion.repository.EtudiantRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/etudiants")
public class EtudiantController {

    private final EtudiantRepository repository;

    public EtudiantController(EtudiantRepository repository) {
        this.repository = repository;
    }

    // READ : afficher tous les etudiants
    @GetMapping
    public List<Etudiant> lister() {
        return repository.findAll();
    }

    // READ : afficher un etudiant par son identifiant
    @GetMapping("/{id}")
    public ResponseEntity<Etudiant> chercher(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // CREATE : ajouter un etudiant
    @PostMapping
    public ResponseEntity<?> creer(@Valid @RequestBody Etudiant etudiant) {
        if (repository.existsByEmail(etudiant.getEmail())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("message", "Cet email est déjà utilisé"));
        }
        Etudiant enregistre = repository.save(etudiant);
        return ResponseEntity.status(HttpStatus.CREATED).body(enregistre);
    }

    // UPDATE : modifier un etudiant existant
    @PutMapping("/{id}")
    public ResponseEntity<?> modifier(@PathVariable Long id, @Valid @RequestBody Etudiant modifications) {
        return repository.findById(id)
                .map(existant -> {
                    if (!existant.getEmail().equals(modifications.getEmail())
                            && repository.existsByEmail(modifications.getEmail())) {
                        return ResponseEntity.status(HttpStatus.CONFLICT)
                                .body((Object) Map.of("message", "Cet email est déjà utilisé"));
                    }
                    existant.setNom(modifications.getNom());
                    existant.setEmail(modifications.getEmail());
                    return ResponseEntity.ok((Object) repository.save(existant));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE : supprimer un etudiant
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> supprimer(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
