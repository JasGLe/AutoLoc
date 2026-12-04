package tn.esprit.autoloc.services;
import tn.esprit.autoloc.entities.Vehicule;
import java.util.List;

public interface IVehiculeService {
    Vehicule ajouterVehicule(Vehicule vehicule);
    Vehicule modifierVehicule(Vehicule vehicule);
    void supprimerVehicule(Long idVehicule);
    List<Vehicule> consulterVehicules();
    Vehicule consulterVehiculeById(Long idVehicule);
    Vehicule affecterEquipement(Long idVehicule, Long idEquipement);
    Vehicule desaffecterEquipement(Long idVehicule, Long idEquipement);
    // Scénario 1
    List<Vehicule> rechercherParMarque(String marque);

    // Scénario 5
    List<Vehicule> rechercherParMarqueContenant(String chaine);

    // Scénario 8
    List<Vehicule> rechercherTarifSuperieurA100();

    // Scénario 11
    List<Vehicule> rechercherDisponiblesParMarque(String marque);

    // Scénario 17
    List<Vehicule> rechercherDisponiblesParTarifCroissant();

    List<Vehicule> getVehiculesByAgence(Long idAgence);

    List<Object[]> countVehiculesByAgence();
}
