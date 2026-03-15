package com.palmtree.booking;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.Rollback;

import com.palmtree.booking.dtos.BookingDto;
import com.palmtree.booking.enums.MealPlan;
import com.palmtree.booking.enums.RateGrantee;
import com.palmtree.booking.enums.RateTypes;
import com.palmtree.booking.exceptions.BookingServiceException;
import com.palmtree.booking.services.BookingService;
import com.palmtree.booking.tables.Booking;
import com.palmtree.booking.tables.Guest;
import com.palmtree.booking.tables.Rates;
import com.palmtree.booking.tables.TravelAgency;

@SpringBootTest
class PalmtreeBookingServiceApplicationTests {

	@Autowired
	private BookingService bookingService;

	@Test
	@Rollback(false)
	void generateNewBooking_test() throws BookingServiceException {
		Booking b = new Booking();
		Guest g = new Guest();
		g.setAdultCount(1);
		g.setArrivalDetails("ad");
		g.setCheckInDate(LocalDateTime.now());
		g.setCheckInTime(LocalDateTime.now());
		g.setCheckOutDate(LocalDateTime.now());
		g.setCheckOutTime(LocalDateTime.now());
		g.setContactNo("contact");
		g.setDurationOfStay(1);
		g.setMealPlan(MealPlan.AP);
		g.setMinorCount(1);
		g.setName("shubham");

		b.setGuest(g);

		TravelAgency a = new TravelAgency();
		a.setAddress("add");
		a.setAgencyName("ABC pvt. ltd");
		a.setAgentName("Abc agent");
		a.setContact("contact");
		a.setEmail("email");
		a.setGst("1");

		b.setAgency(a);

		Rates r = new Rates();
		r.setGrantee(RateGrantee.HOTEL);
		r.setGst(1);
		r.setOtherTax(10);
		r.setPrice(100);
		r.setType(RateTypes.SINGLE);
		r.setUnit(1);

		Rates r0 = new Rates();
		r0.setGrantee(RateGrantee.TRAVEL_AGENCY);
		r0.setGst(2);
		r0.setOtherTax(20);
		r0.setPrice(150);
		r0.setType(RateTypes.SINGLE);
		r0.setUnit(2);

		java.util.List<Rates> rt = new ArrayList<>();
		rt.add(r);
		rt.add(r0);

		b.setRates(rt);

		b.setUniqueId("uid");

		b.setDeleted(false);

		b.setDestination("dest");
		b.setHotelAddress("add");
		b.setHotelName("gg");
		
		bookingService.createBooking(new BookingDto(b));
		
		

		assertTrue(b.getId() != null);

	}

}
