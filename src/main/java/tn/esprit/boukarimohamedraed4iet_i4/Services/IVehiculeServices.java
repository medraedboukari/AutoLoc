package tn.esprit.boukarimohamedraed4iet_i4.Services;

import tn.esprit.boukarimohamedraed4iet_i4.Domain.Vehicule;
import tn.esprit.boukarimohamedraed4iet_i4.Domain.CategorieVehicule;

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
}
