package tn.esprit.autolocc.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import tn.esprit.autolocc.entities.Vehicule;
import tn.esprit.autolocc.entities.enums.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {

    // Scénario 1 : véhicules d'une marque précise
    List<Vehicule> findByMarque(String marque);

    // Scénario 5 : marque contenant une chaîne saisie (insensible à la casse)
    List<Vehicule> findByMarqueContainingIgnoreCase(String chaine);

    // Scénario 8 : tarif journalier supérieur à une valeur (100 DT)
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    // Scénario 11 : marque donnée ET statut donné (DISPONIBLE)
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);

    // Scénario 17 : véhicules d'un statut donné triés par tarif croissant
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);
}