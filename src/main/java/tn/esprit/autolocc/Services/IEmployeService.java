package tn.esprit.autolocc.Services;

import tn.esprit.autolocc.entities.Employe;

import java.util.List;

public interface IEmployeService {
    Employe ajouterEmploye(Employe employe);

    Employe modifierEmploye(Employe employe);

    List<Employe> consulterEmployes();

    Employe consulterEmployeById(Long idEmploye);

    void supprimerEmployeById(Long idEmploye);

    // Scénario 1 : mutation d'un employé
    Employe desaffecterEmploye(Long idEmploye);

    Employe affecterEmploye(Long idEmploye, Long idAgence);
}