package tn.esprit.boukarimohamedraed4iet_i4.WebController.dto;

import java.time.LocalDate;

/** Représentation d'une maintenance exposée par l'API. */
public record MaintenanceDTO(
        Long idMaintenance,
        LocalDate dateDebut,
        LocalDate dateFin,
        String description,
        Long vehiculeId
) {
}
