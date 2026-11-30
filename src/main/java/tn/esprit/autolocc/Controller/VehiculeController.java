package tn.esprit.autolocc.Controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import tn.esprit.autolocc.Services.IVehiculeService;
import tn.esprit.autolocc.entities.Vehicule;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/vehicules")
public class VehiculeController {
    private final IVehiculeService vehiculeService;

    public VehiculeController(IVehiculeService vehiculeService) {
        this.vehiculeService = vehiculeService;
    }

    @PostMapping
    public Vehicule ajouter(@RequestBody Vehicule vehicule) {
        return vehiculeService.ajouterVehicule(vehicule);
    }

    @GetMapping
    public List<Vehicule> afficher() {
        return vehiculeService.consulterVehicules();
    }

    @GetMapping("/{id}")
    public Vehicule rechercher(@PathVariable Long id) {
        return vehiculeService.consulterVehiculeById(id);
    }

    @PutMapping
    public Vehicule modifier(@RequestBody Vehicule vehicule) {
        return vehiculeService.modifierVehicule(vehicule);
    }

    @DeleteMapping("/{id}")
    public void supprimer(@PathVariable Long id) {
        vehiculeService.supprimerVehiculeById(id);
    }

    // ===== Atelier Keyword =====

    // Scénario 1 : GET /vehicules/marque/Toyota
    @GetMapping("/marque/{marque}")
    public List<Vehicule> parMarque(@PathVariable String marque) {
        return vehiculeService.rechercherParMarque(marque);
    }

    // Scénario 5 : GET /vehicules/recherche?marque=toy
    @GetMapping("/recherche")
    public List<Vehicule> parMarqueContenant(@RequestParam("marque") String chaine) {
        return vehiculeService.rechercherParMarqueContenant(chaine);
    }

    // Scénario 8 : GET /vehicules/tarif-superieur?tarif=100
    @GetMapping("/tarif-superieur")
    public List<Vehicule> tarifSuperieur(@RequestParam(defaultValue = "100") BigDecimal tarif) {
        return vehiculeService.rechercherTarifSuperieurA(tarif);
    }

    // Scénario 11 : GET /vehicules/disponibles/marque/Toyota
    @GetMapping("/disponibles/marque/{marque}")
    public List<Vehicule> disponiblesParMarque(@PathVariable String marque) {
        return vehiculeService.rechercherDisponiblesParMarque(marque);
    }

    // Scénario 17 : GET /vehicules/disponibles/tri-tarif
    @GetMapping("/disponibles/tri-tarif")
    public List<Vehicule> disponiblesTriesParTarif() {
        return vehiculeService.consulterDisponiblesTriesParTarifCroissant();
    }
}