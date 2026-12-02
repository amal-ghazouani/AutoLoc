
package esprit.tn.projetsi.RestController;

import esprit.tn.projetsi.domain.Vehicule;
import esprit.tn.projetsi.domain.CategorieVehicule;
import esprit.tn.projetsi.domain.StatutVehicule;
import esprit.tn.projetsi.services.IVehicule;

import jakarta.validation.Valid;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/Vehicule")
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class VehiculeController {

    IVehicule iVehicule;

    // CREATE
    @PostMapping("/AddVehicule")
    public Vehicule addVehicule(@Valid @RequestBody Vehicule vehicule) {
        return iVehicule.addVehicule(vehicule);
    }

    // SCENARIO 1 : RECHERCHER LES VEHICULES PAR MARQUE
    @GetMapping("/rechercherParMarque/{marque}")
    public List<Vehicule> rechercherParMarque(
            @PathVariable String marque) {

        return iVehicule.rechercherVehiculesParMarque(marque);
    }

    // SCENARIO 2 : RECHERCHER LES VEHICULES PAR CATEGORIE
    @GetMapping("/rechercherParCategorie/{categorie}")
    public List<Vehicule> rechercherParCategorie(
            @PathVariable CategorieVehicule categorie) {

        return iVehicule.rechercherVehiculesParCategorie(categorie);
    }

    // SCENARIO 3 : RECHERCHER LES VEHICULES PAR STATUT
    @GetMapping("/rechercherParStatut/{statut}")
    public List<Vehicule> rechercherParStatut(
            @PathVariable StatutVehicule statut) {

        return iVehicule.rechercherVehiculesParStatut(statut);
    }

    // DESAFFECTER UN VEHICULE DE SON AGENCE
    @PutMapping("/desaffecterVehicule/{idVehicule}")
    public ResponseEntity<Void> desaffecterVehicule(
            @PathVariable Long idVehicule) {

        iVehicule.desaffecterVehicule(idVehicule);

        return ResponseEntity.noContent().build();
    }

    // READ ALL
    @GetMapping("/GetAll")
    public List<Vehicule> getAll() {
        return iVehicule.retrieveAllVehicules();
    }

    // READ BY ID
    @GetMapping("/GetVehicule/{id}")
    public ResponseEntity<Vehicule> getVehicule(
            @PathVariable Long id) {

        return iVehicule.retrieveVehicule(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // UPDATE
    @PutMapping("/updateVehicule")
    public Vehicule updateVehicule(@RequestBody Vehicule vehicule) {
        return iVehicule.updateVehicule(vehicule);
    }

    // DELETE
    @DeleteMapping("/deleteVehicule/{id}")
    public void deleteVehicule(@PathVariable Long id) {
        iVehicule.removeVehicule(id);
    }

    // AFFECTER UN VEHICULE A UNE AGENCE
    @PutMapping("/affecterVehicule/{idVehicule}/{idAgence}")
    public Vehicule affecterVehicule(
            @PathVariable Long idVehicule,
            @PathVariable Long idAgence) {

        return iVehicule.affecterVehicule(idVehicule, idAgence);
    }

    // AFFECTER UN EQUIPEMENT A UN VEHICULE
    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {

        return iVehicule.affecterEquipement(idVehicule, idEquipement);
    }

    // DESAFFECTER UN EQUIPEMENT D'UN VEHICULE
    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {

        return iVehicule.desaffecterEquipement(idVehicule, idEquipement);
    }
}
