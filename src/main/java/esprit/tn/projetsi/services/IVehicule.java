
package esprit.tn.projetsi.services;

import esprit.tn.projetsi.domain.Vehicule;
import esprit.tn.projetsi.domain.CategorieVehicule;
import esprit.tn.projetsi.domain.StatutVehicule;

import java.util.List;
import java.util.Optional;

public interface IVehicule {

    // CREATE
    Vehicule addVehicule(Vehicule vehicule);

    // READ
    List<Vehicule> retrieveAllVehicules();

    Optional<Vehicule> retrieveVehicule(Long idVehicule);

    // SCENARIO 1 : RECHERCHE PAR MARQUE
    List<Vehicule> rechercherVehiculesParMarque(String marque);

    // SCENARIO 2 : RECHERCHE PAR CATEGORIE
    List<Vehicule> rechercherVehiculesParCategorie(CategorieVehicule categorie);

    // SCENARIO 3 : RECHERCHE PAR STATUT
    List<Vehicule> rechercherVehiculesParStatut(StatutVehicule statut);

    // UPDATE
    Vehicule updateVehicule(Vehicule vehicule);

    // DELETE
    void removeVehicule(Long idVehicule);

    // AFFECTATION ET DESAFFECTATION
    Vehicule affecterVehicule(Long idVehicule, Long idAgence);

    void desaffecterVehicule(Long idVehicule);

    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);

    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);
}
