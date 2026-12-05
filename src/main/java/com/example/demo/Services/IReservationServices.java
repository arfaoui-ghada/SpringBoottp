package com.example.demo.Services;


import com.example.demo.Reservation;

import java.time.LocalDate;
import java.util.List;

public interface IReservationServices {
    Reservation addReservation (Reservation reservation);
    Reservation getReservation(Long id);
    Reservation updateReservation (Long id, Reservation reservation);
    void deleteReservation(Long id);
    List<Reservation> getAll();
    List<Reservation> afficherReservationParDate(LocalDate date);
}
