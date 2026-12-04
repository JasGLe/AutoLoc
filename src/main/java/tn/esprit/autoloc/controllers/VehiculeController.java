package tn.esprit.autoloc.controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tn.esprit.autoloc.entities.Vehicule;
import tn.esprit.autoloc.services.IVehiculeService;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping("vehicule")
public class VehiculeController {
    private final IVehiculeService vehiculeService;

    @PostMapping("/ajouter")
    public Vehicule ajouterVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.ajouterVehicule(vehicule);
    }

    @DeleteMapping("/supprimer/{idVehicule}")
    public void supprimerVehicule(@PathVariable Long idVehicule) {
        vehiculeService.supprimerVehicule(idVehicule);
    }

    @GetMapping("/getbyId/{idVehicule}")
    public Vehicule consulterVehiculeById(@PathVariable Long idVehicule) {
        return vehiculeService.consulterVehiculeById(idVehicule);
    }

    @PutMapping
    public Vehicule modifierVehicule(@RequestBody Vehicule vehicule) {
        return vehiculeService.modifierVehicule(vehicule);
    }

    @GetMapping
    public List<Vehicule> consulterVehicules() {
        return vehiculeService.consulterVehicules();
    }

    @PutMapping("/affecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule affecterEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {

        return vehiculeService.affecterEquipement(idVehicule, idEquipement);
    }

    @PutMapping("/desaffecterEquipement/{idVehicule}/{idEquipement}")
    public Vehicule desaffecterEquipement(
            @PathVariable Long idVehicule,
            @PathVariable Long idEquipement) {

        return vehiculeService.desaffecterEquipement(idVehicule, idEquipement);
    }
    // Scénario 1
    @GetMapping("/marque")
    public List<Vehicule> rechercherParMarque(@RequestParam String marque) {
        return vehiculeService.rechercherParMarque(marque);
    }

    // Scénario 5
    @GetMapping("/marque/contient")
    public List<Vehicule> rechercherParMarqueContenant(@RequestParam String chaine) {
        return vehiculeService.rechercherParMarqueContenant(chaine);
    }

    // Scénario 8
    @GetMapping("/tarif/superieur-100")
    public List<Vehicule> rechercherTarifSuperieurA100() {
        return vehiculeService.rechercherTarifSuperieurA100();
    }

    // Scénario 11
    @GetMapping("/disponibles/marque")
    public List<Vehicule> rechercherDisponiblesParMarque(@RequestParam String marque) {
        return vehiculeService.rechercherDisponiblesParMarque(marque);
    }

    // Scénario 17
    @GetMapping("/disponibles/tarif-croissant")
    public List<Vehicule> rechercherDisponiblesParTarifCroissant() {
        return vehiculeService.rechercherDisponiblesParTarifCroissant();
    }
    @GetMapping("/agence/{idAgence}")
    public List<Vehicule> getVehiculesByAgence(@PathVariable Long idAgence) {
        return vehiculeService.getVehiculesByAgence(idAgence);
    }
    @GetMapping("/count-by-agence")
    public List<Object[]> countVehiculesByAgence() {
        return vehiculeService.countVehiculesByAgence();
    }
}
