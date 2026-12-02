
package esprit.tn.projetsi.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import esprit.tn.projetsi.domain.Vehicule;
import esprit.tn.projetsi.domain.CategorieVehicule;
import esprit.tn.projetsi.domain.StatutVehicule;

import java.util.List;

@Repository
public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    // SCENARIO 1 : RECHERCHE PAR MARQUE
    List<Vehicule> findByMarque(String marque);

    // SCENARIO 2 : RECHERCHE PAR CATEGORIE
    List<Vehicule> findByCategorie(CategorieVehicule categorie);

    // SCENARIO 3 : RECHERCHE PAR STATUT
    List<Vehicule> findByStatut(StatutVehicule statut);

}
