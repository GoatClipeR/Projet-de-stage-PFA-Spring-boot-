package com.example.ribgen.controller;

import com.example.ribgen.model.Rib;
import com.example.ribgen.service.RibService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;





@RestController
@RequestMapping("/ribs")
@CrossOrigin(origins = "http://localhost:3000")
public class RibController {

    @Autowired
    private RibService ribService;

    // ✅ Route : POST /ribs
   
    @PostMapping
    public ResponseEntity<?> genererRib(
            @RequestParam String codeDevise,
            @RequestParam String codeAgence,
            @RequestParam String serieCompte
    ) {
        try {
            Rib rib = ribService.genererRib(codeDevise, codeAgence, serieCompte);
            return ResponseEntity.ok(rib);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        } catch (Exception e) {
            return ResponseEntity.internalServerError().body("Erreur serveur : " + e.getMessage());
        }
    }

    // ✅ GET /ribs → Liste complète
    @GetMapping
    public List<Rib> getAllRibs() {
        return ribService.getAllRibs();
    }


    // ✅ DELETE /ribs/{id} → Supprimer un RIB
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteRib(@PathVariable Long id) {
        try {
            ribService.deleteRib(id);
            return ResponseEntity.ok("RIB supprimé avec succès.");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erreur : " + e.getMessage());
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Rib> updateRib(
            @PathVariable Long id,
            @RequestParam String codeDevise,
            @RequestParam String codeAgence,
            @RequestParam String serieCompte
    ) {
        try {
            Rib updatedRib = ribService.updateRib(id, codeDevise, codeAgence, serieCompte);
            return ResponseEntity.ok(updatedRib);
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}
