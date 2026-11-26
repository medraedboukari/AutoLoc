package tn.esprit.boukarimohamedraed4iet_i4.WebController.dto;

import tn.esprit.boukarimohamedraed4iet_i4.Domain.Equipement;
import tn.esprit.boukarimohamedraed4iet_i4.Domain.Vehicule;

import java.util.Collections;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

public interface VehiculeMapper {

    static VehiculeDTO toDto(Vehicule vehicule) {
        if (vehicule == null) {
            return null;
        }

        Set<Long> equipementIds = vehicule.getEquipements() == null
                ? Collections.emptySet()
                : vehicule.getEquipements().stream()
                .map(Equipement::getIdEquipement)
                .filter(Objects::nonNull)
                .collect(Collectors.toUnmodifiableSet());

        return new VehiculeDTO(
                vehicule.getIdvehicule(),
                vehicule.getImmatriculation(),
                vehicule.getMarque(),
                vehicule.getModele(),
                vehicule.getCategorie(),
                vehicule.getTarifJournalier(),
                vehicule.getStatut(),
                vehicule.getAgence() == null ? null : vehicule.getAgence().getIdAgence(),
                equipementIds
        );
    }
}
