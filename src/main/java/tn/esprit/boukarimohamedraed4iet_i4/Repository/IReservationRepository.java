package tn.esprit.boukarimohamedraed4iet_i4.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import tn.esprit.boukarimohamedraed4iet_i4.Domain.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationRepository extends JpaRepository<Reservation, Long> {
    List<Reservation> findByClient_email(String clientEmail);

    @Query("""
            SELECT res
            FROM Reservation res
            WHERE res.dateDebut < :date""")


    List<Reservation> afficherReservationParDate(@Param("date") LocalDate date);
}
