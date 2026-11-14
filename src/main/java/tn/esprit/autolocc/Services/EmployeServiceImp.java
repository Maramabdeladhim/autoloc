package tn.esprit.autolocc.Services;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import tn.esprit.autolocc.entities.Agence;
import tn.esprit.autolocc.entities.Employe;
import tn.esprit.autolocc.repositories.AgenceRepository;
import tn.esprit.autolocc.repositories.EmployeRepository;

import java.util.List;

@Service
public class EmployeServiceImp implements IEmployeService {
    private final EmployeRepository employeRepository;
    private final AgenceRepository agenceRepository;

    public EmployeServiceImp(EmployeRepository employeRepository, AgenceRepository agenceRepository) {
        this.employeRepository = employeRepository;
        this.agenceRepository = agenceRepository;
    }

    @Override
    public Employe ajouterEmploye(Employe employe) {
        return employeRepository.save(employe);
    }

    @Override
    public Employe modifierEmploye(Employe employe) {
        return employeRepository.save(employe);
    }

    @Override
    public List<Employe> consulterEmployes() {
        return employeRepository.findAll();
    }

    @Override
    public Employe consulterEmployeById(Long idEmploye) {
        return employeRepository.findById(idEmploye)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Employé introuvable : " + idEmploye));
    }

    @Override
    public void supprimerEmployeById(Long idEmploye) {
        employeRepository.deleteById(idEmploye);
    }

    // Scénario 1 : mutation d'un employé
    @Override
    @Transactional
    public Employe desaffecterEmploye(Long idEmploye) {
        Employe employe = consulterEmployeById(idEmploye);
        Agence agence = employe.getAgence();
        if (agence != null) {
            agence.removeEmploye(employe);
        }
        employe.setAgence(null); // nécessaire : l'agence est un proxy lazy, removeEmploye ne la remet pas toujours à null
        return employeRepository.save(employe);
    }

    @Override
    @Transactional
    public Employe affecterEmploye(Long idEmploye, Long idAgence) {
        Employe employe = consulterEmployeById(idEmploye);
        Agence agence = agenceRepository.findById(idAgence)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Agence introuvable : " + idAgence));
        agence.addEmploye(employe);
        return employeRepository.save(employe);
    }
}