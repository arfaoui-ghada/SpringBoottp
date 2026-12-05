package com.example.demo.Repository;

import com.example.demo.Reservation;
import org.hibernate.validator.internal.util.actions.LoadClass;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface IReservationRepository extends JpaRepository<Reservation,Long> {
    @Query("select res from Reservation res where res.dateDebut < :d")
    List<Reservation> afficherReservationParDate(@Param("d") LocalDate date);
}
