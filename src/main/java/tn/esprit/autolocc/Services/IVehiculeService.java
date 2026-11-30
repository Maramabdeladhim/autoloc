package tn.esprit.autolocc.Services;

import tn.esprit.autolocc.entities.Vehicule;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeService {
    Vehicule ajouterVehicule(Vehicule vehicule);

    Vehicule modifierVehicule(Vehicule vehicule);

    List<Vehicule> consulterVehicules();

    Vehicule consulterVehiculeById(Long idVehicule);

    void supprimerVehiculeById(Long idVehicule);

    // Scénario 1
    List<Vehicule> rechercherParMarque(String marque);

    // Scénario 5
    List<Vehicule> rechercherParMarqueContenant(String chaine);

    // Scénario 8
    List<Vehicule> rechercherTarifSuperieurA(BigDecimal tarif);

    // Scénario 11
    List<Vehicule> rechercherDisponiblesParMarque(String marque);

    // Scénario 17
    List<Vehicule> consulterDisponiblesTriesParTarifCroissant();
}