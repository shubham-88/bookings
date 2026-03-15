package com.palmtree.booking.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.palmtree.booking.tables.Booking;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

	@Query("select b from Booking b join fetch b.agency join fetch b.guest join fetch b.rates where b.id =	:ID")
	public Booking loadBookingWithRelations(@Param("ID") Long id);

}
