package com.weIntern.smartlibrarymanagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.weIntern.smartlibrarymanagement.entity.Reservation;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
}
