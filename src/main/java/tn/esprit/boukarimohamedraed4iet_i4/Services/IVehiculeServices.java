package tn.esprit.boukarimohamedraed4iet_i4.Services;

import tn.esprit.boukarimohamedraed4iet_i4.Domain.Vehicule;
import tn.esprit.boukarimohamedraed4iet_i4.Domain.CategorieVehicule;
import tn.esprit.boukarimohamedraed4iet_i4.Domain.StatutVehicule;
import tn.esprit.boukarimohamedraed4iet_i4.WebController.dto.NbVehiculesAgenceDTO;
import tn.esprit.boukarimohamedraed4iet_i4.WebController.dto.VehiculeRequestDTO;
import tn.esprit.boukarimohamedraed4iet_i4.WebController.dto.VehiculeResponseDTO;
import tn.esprit.boukarimohamedraed4iet_i4.WebController.dto.VehiculeResumeDTO;

import java.math.BigDecimal;
import java.util.List;

public interface IVehiculeServices {
    Vehicule getById(long id);
    Vehicule add(Vehicule vehicule);
    Vehicule update(Vehicule vehicule);
    void deleteById(long id);
    List<Vehicule> findAll();
    Vehicule assignToAgence(Long vehiculeId, Long agenceId);
    Vehicule unassignFromAgence(Long vehiculeId);
    Vehicule assignToEquipement(Long vehiculeId, Long equipementId);
    Vehicule unassignFromEquipement(Long vehiculeId, Long equipementId);
    List<Vehicule> getAllByCategorie(CategorieVehicule categorie);
    List<Vehicule> getAllByCategorieAndTarifJournalierBetween(CategorieVehicule categorie, BigDecimal min, BigDecimal max);
    VehiculeResponseDTO findResponseById(Long id);
    VehiculeResponseDTO createFromRequest(VehiculeRequestDTO dto);
    List<VehiculeResumeDTO> findAllResumes();
    List<VehiculeResumeDTO> findByMarque(String marque);
    List<VehiculeResumeDTO> findByCategorieAndStatut(CategorieVehicule categorie, StatutVehicule statut);
    List<VehiculeResumeDTO> findByTarif(BigDecimal min, BigDecimal max);
    List<VehiculeResumeDTO> findByModele(String motCle);
    List<VehiculeResumeDTO> findByCategories(List<CategorieVehicule> categories);
    boolean immatriculationExiste(String immatriculation);
    long compterParStatut(StatutVehicule statut);
    List<VehiculeResumeDTO> findTroisMoinsChers();
    List<VehiculeResumeDTO> findByAgence(Long agenceId);
    List<VehiculeResumeDTO> findSansAgence();
    List<VehiculeResumeDTO> findByVilleAgence(String ville);
    List<VehiculeResumeDTO> findByEquipement(String libelle);
    List<VehiculeResumeDTO> findAvecAuMoinsNEquipements(long n);
    List<VehiculeResumeDTO> findReservesParClient(Long clientId);
    List<VehiculeResumeDTO> findJamaisReserves();
    List<VehiculeResumeDTO> findEnMaintenanceLe(java.time.LocalDate date);
    List<NbVehiculesAgenceDTO> compterParAgence();

    void Alert();
}
