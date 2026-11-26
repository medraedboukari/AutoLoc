package tn.esprit.boukarimohamedraed4iet_i4.WebController.dto;

import tn.esprit.boukarimohamedraed4iet_i4.Domain.Maintenance;

public interface MaintenanceMapper {

    static MaintenanceDTO toDto(Maintenance maintenance) {
        if (maintenance == null) {
            return null;
        }

        return new MaintenanceDTO(
                maintenance.getIdMaintenance(),
                maintenance.getDateDebut(),
                maintenance.getDateFin(),
                maintenance.getDescription(),
                maintenance.getVehicule() == null ? null : maintenance.getVehicule().getIdvehicule()
        );
    }
}
