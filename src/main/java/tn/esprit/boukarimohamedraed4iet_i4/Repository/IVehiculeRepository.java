package tn.esprit.boukarimohamedraed4iet_i4.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.boukarimohamedraed4iet_i4.Domain.CategorieVehicule;
import tn.esprit.boukarimohamedraed4iet_i4.Domain.StatutVehicule;
import tn.esprit.boukarimohamedraed4iet_i4.Domain.Vehicule;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface IVehiculeRepository extends JpaRepository<Vehicule, Long> {
    List<Vehicule> findByCategorie(CategorieVehicule categorie);
    List<Vehicule> findByCategorieAndTarifJournalierBetween(CategorieVehicule categorie, BigDecimal min, BigDecimal max);
    List<Vehicule> findByMarque(String marque);
    List<Vehicule> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut);
    List<Vehicule> findByTarifJournalierBetweenOrderByTarifJournalierAsc(BigDecimal min, BigDecimal max);
    List<Vehicule> findByModeleContainingIgnoreCase(String motCle);
    List<Vehicule> findByCategorieIn(List<CategorieVehicule> categories);
    boolean existsByImmatriculation(String immatriculation);
    long countByStatut(StatutVehicule statut);
    List<Vehicule> findTop3ByOrderByTarifJournalierAsc();
    List<Vehicule> findByAgence_IdAgence(Long agenceId);
    List<Vehicule> findByAgenceIsNull();

    @Query("SELECT v FROM Vehicule v JOIN v.agence a WHERE a.ville = :ville")
    List<Vehicule> findByVilleAgence(@Param("ville") String ville);
    @Query("SELECT DISTINCT v FROM Vehicule v JOIN v.equipements e WHERE e.libelle = :libelle")
    List<Vehicule> findByEquipement(@Param("libelle") String libelle);
    @Query("SELECT v FROM Vehicule v JOIN v.equipements e GROUP BY v HAVING COUNT(e) >= :n")
    List<Vehicule> findAvecAuMoinsNEquipements(@Param("n") long n);
    @Query("SELECT DISTINCT v FROM Vehicule v JOIN v.reservations r JOIN r.client c WHERE c.idClient = :clientId")
    List<Vehicule> findReservesParClient(@Param("clientId") Long clientId);
    @Query("SELECT v FROM Vehicule v LEFT JOIN v.reservations r WHERE r IS NULL")
    List<Vehicule> findJamaisReserves();
    @Query("SELECT DISTINCT v FROM Vehicule v JOIN v.maintenances m WHERE :date BETWEEN m.dateDebut AND m.dateFin")
    List<Vehicule> findEnMaintenanceLe(@Param("date") LocalDate date);
    @Query("SELECT DISTINCT v FROM Vehicule v JOIN FETCH v.agence LEFT JOIN FETCH v.equipements WHERE v.idvehicule = :id")
    Optional<Vehicule> findByIdAvecEquipements(@Param("id") Long id);
    @Query("SELECT new tn.esprit.boukarimohamedraed4iet_i4.WebController.dto.NbVehiculesAgenceDTO(a.nom, COUNT(v)) FROM Agence a LEFT JOIN a.vehicules v GROUP BY a.idAgence, a.nom")
    List<tn.esprit.boukarimohamedraed4iet_i4.WebController.dto.NbVehiculesAgenceDTO> compterParAgence();
}
