package tn.esprit.autoloc.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.autoloc.entities.Vehicule;
import tn.esprit.autoloc.entities.enums.StatutVehicule;

import java.math.BigDecimal;
import java.util.List;

public interface VehiculeRepository extends JpaRepository<Vehicule, Long> {
    // Scénario 1 : Recherche par marque exacte
    List<Vehicule> findByMarque(String marque);

    // Scénario 5 : Recherche par marque contenant une chaîne
    List<Vehicule> findByMarqueContaining(String chaine);

    // Scénario 8 : Recherche avec un tarif supérieur à une valeur
    List<Vehicule> findByTarifJournalierGreaterThan(BigDecimal tarif);

    // Scénario 11 : Recherche par marque ET statut
    List<Vehicule> findByMarqueAndStatut(String marque, StatutVehicule statut);

    // Scénario 17 : Véhicules disponibles triés par tarif croissant
    List<Vehicule> findByStatutOrderByTarifJournalierAsc(StatutVehicule statut);

    @Query("SELECT v FROM Vehicule v WHERE v.agence.idAgence = :idAgence")
    List<Vehicule> getVehiculesByAgence(@Param("idAgence") Long idAgence);

    @Query("SELECT v.agence.idAgence, COUNT(v) " +
            "FROM Vehicule v " +
            "GROUP BY v.agence.idAgence")
    List<Object[]> countVehiculesByAgence();
}
