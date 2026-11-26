package tn.esprit.boukarimohamedraed4iet_i4.WebController.dto;

import tn.esprit.boukarimohamedraed4iet_i4.Domain.CategorieVehicule;
import tn.esprit.boukarimohamedraed4iet_i4.Domain.StatutVehicule;

import java.math.BigDecimal;
import java.util.Set;


public record VehiculeDTO(
        Long idVehicule,
        String immatriculation,
        String marque,
        String modele,
        CategorieVehicule categorie,
        BigDecimal tarifJournalier,
        StatutVehicule statut,
        Long agenceId,
        Set<Long> equipementIds
) {
}
