package com.devsenior.camiloa.reservation.repository;

import java.time.LocalDate;
import java.time.LocalTime;
import org.springframework.data.jpa.repository.JpaRepository;
import com.devsenior.camiloa.reservation.entity.ReservationEntity;

public interface ReservationRepository extends JpaRepository<ReservationEntity, Long> {
    //Metodo para verificar si ya existe una reserva para la fecha y hora especificada
    boolean existsByDateAndTime(LocalDate date, LocalTime time);
}