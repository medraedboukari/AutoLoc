package tn.esprit.boukarimohamedraed4iet_i4.WebController;

import tn.esprit.boukarimohamedraed4iet_i4.Domain.StatutReservation;

import java.time.LocalDate;

/** Données nécessaires pour créer une réservation sans relations JPA imbriquées. */
public record ReservationRequest(
        LocalDate dateDebut,
        LocalDate dateFin,
        StatutReservation statut
) {
}
