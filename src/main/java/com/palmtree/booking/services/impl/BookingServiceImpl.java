package com.palmtree.booking.services.impl;

import java.security.SecureRandom;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

import org.apache.commons.lang3.RandomStringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.stereotype.Service;

import com.palmtree.booking.constants.Constants;
import com.palmtree.booking.dtos.BookingDto;
import com.palmtree.booking.exceptions.BookingServiceException;
import com.palmtree.booking.repos.BookingRepository;
import com.palmtree.booking.services.BookingService;
import com.palmtree.booking.tables.Booking;

@Service
public class BookingServiceImpl implements BookingService {

	private final SecureRandom secureRandom = new SecureRandom();

	private static final Logger LOGGER = LoggerFactory.getLogger(BookingServiceImpl.class);

	@Autowired
	private BookingRepository bookingRepo;

	@Override
	public String generateBookingId() throws BookingServiceException {
		LOGGER.info("Generating booking id for this booking.");
		boolean isBookingIdExists = true;
		String bookingId = null;
		try {
			final int currentYear = Calendar.getInstance().get(Calendar.YEAR);

			final StringBuilder fileIDBuilder = new StringBuilder();
			fileIDBuilder.append(currentYear % 10);
			fileIDBuilder.append(Constants.BOOKING_ID_IDENTIFIER);
			fileIDBuilder.append(getRandomAreaCode());

			fileIDBuilder.append("%1s");

			int i = 0;

			do {
				StringBuilder randomString = new StringBuilder();
				randomAlphaString(Constants.ALPHA_NUM_LENGTH, randomString);
				bookingId = String.format(fileIDBuilder.toString(), randomString.toString());

				isBookingIdExists = isBookingIdExists(bookingId);

			} while (isBookingIdExists && (i++ < Constants.FILE_ID_TRY_COUNT));

		} catch (Exception e) {
			throw new BookingServiceException("Error while generating Booking Id.", e);
		}

		if (isBookingIdExists) {
			throw new BookingServiceException("New Booking Id could not generated.");
		}
		LOGGER.info("Booking id generated successfully - {}", bookingId);
		return bookingId;
	}

	private boolean isBookingIdExists(String bookingId) {
		LOGGER.info("Checking if generated booking id - {}, already exist in pmhdb.", bookingId);
		ExampleMatcher modelMatcher = ExampleMatcher.matching().withIgnorePaths("id").withMatcher("uniqueId",
				ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase());
		Booking b = new Booking();
		b.setUniqueId(bookingId);
		org.springframework.data.domain.Example<Booking> example = org.springframework.data.domain.Example.of(b,
				modelMatcher);
		boolean exists = bookingRepo.exists(example);
		LOGGER.info("Generated booking id - {} , is already exist in pmhdb ? : {}", bookingId, exists);
		return exists;
	}

	private void randomAlphaString(final int length, StringBuilder fileIdFinal) {
		int randomNumber = 0;
		int maxNum = 1;
		for (int i = 0; i < length; i++) {
			maxNum = maxNum * 36;
		}

		do {
			synchronized (Constants.ALPHA) {
				randomNumber = secureRandom.nextInt(maxNum);
			}
		} while (randomNumber == 0);

		String alphaNum = convertNumberToAlpha(randomNumber);
		fileIdFinal.append(alphaNum);

		int alphaNumLength = alphaNum.length();
		if (alphaNumLength < length) {
			randomAlphaString(length - alphaNumLength, fileIdFinal);
		}
	}

	public String convertNumberToAlpha(int number) {
		final StringBuilder alhpaString = new StringBuilder();
		do {
			final int modulas = number % Constants.ALPHA.toString().length();
			number = number / Constants.ALPHA.toString().length();
			alhpaString.append(Constants.ALPHA.toString().charAt(modulas));
		} while (number != 0);

		return alhpaString.toString();
	}

	private String getRandomAreaCode() {
		int length = 3;
		boolean useLetters = true;
		boolean useNumbers = false;
		String generatedString = RandomStringUtils.random(length, useLetters, useNumbers);
		return generatedString.toUpperCase();
	}

	@Override
	public BookingDto createBooking(BookingDto bookingDto) throws BookingServiceException {
		LOGGER.info("Booking creation in progress.");
		BookingDto dto = null;
		try {
			String bookingId = generateBookingId();
			Booking booking = bookingDto.getData();
			long durationOfStay = ChronoUnit.DAYS.between(booking.getGuest().getCheckInDate(),
					booking.getGuest().getCheckOutDate());
			booking.setUniqueId(bookingId);
			booking.getGuest().setDurationOfStay((int) durationOfStay);
			Booking savedBooking = bookingRepo.save(booking);
			dto = populateBookingDto(savedBooking);
		} catch (Exception e) {
			throw new BookingServiceException("There is an error while creating this booking.", e);
		}
		return dto;

	}

	private BookingDto populateBookingDto(Booking booking) {
		BookingDto dto = new BookingDto();
		dto.setId(booking.getId());
		dto.setUid(booking.getUniqueId());
		dto.setGuestName(booking.getGuest().getName());
		dto.setCheckIn(booking.getGuest().getCheckInDate());
		dto.setCheckOut(booking.getGuest().getCheckOutDate());
		dto.setAdultCount(booking.getGuest().getAdultCount());
		dto.setMinorCount(booking.getGuest().getMinorCount());
		dto.setData(null);
		return dto;
	}

	@Override
	public List<BookingDto> findAllBookings() throws BookingServiceException {
		LOGGER.info("Fetching all Bookings in progress.");
		List<BookingDto> bookingDtos = new ArrayList<BookingDto>();
		try {

			List<Booking> bookings = bookingRepo.findAll();
			for (Booking booking : bookings) {
				if (booking.isDeleted())
					continue;

				BookingDto dto = new BookingDto();
				dto.setId(booking.getId());
				dto.setUid(booking.getUniqueId());
				dto.setGuestName(booking.getGuest().getName());
				dto.setCheckIn(booking.getGuest().getCheckInDate());
				dto.setCheckOut(booking.getGuest().getCheckOutDate());
				dto.setAdultCount(booking.getGuest().getAdultCount());
				dto.setMinorCount(booking.getGuest().getMinorCount());
				dto.setData(null);
				bookingDtos.add(dto);
			}
		} catch (Exception e) {
			throw new BookingServiceException("Error while finding all bookings.", e);
		}
		return bookingDtos;
	}

	@Override
	public BookingDto findBookingById(Long id) throws BookingServiceException {
		LOGGER.info("Finding Booking with ID in progress.");
		BookingDto dto = null;
		try {
			Booking b = bookingRepo.loadBookingWithRelations(id);
			dto = new BookingDto(b);
		} catch (Exception e) {
			throw new BookingServiceException("Error while execution Finding Booking with ID ", e);
		}
		return dto;
	}

	@Override
	public BookingDto updateBooking(BookingDto bookingDto) throws BookingServiceException {
		LOGGER.info("Update Booking in progress.");
		BookingDto dto = null;
		try {
			Booking booking = bookingDto.getData();
			long durationOfStay = ChronoUnit.DAYS.between(booking.getGuest().getCheckInDate(),
					booking.getGuest().getCheckOutDate());
			booking.getGuest().setDurationOfStay((int) durationOfStay);
			Booking b = bookingRepo.save(booking);
			dto = new BookingDto(b);
		} catch (Exception e) {
			throw new BookingServiceException("Error while execution Update Booking", e);
		}
		return dto;
	}

	@Override
	public boolean deleteBookingById(Long id) throws BookingServiceException {
		LOGGER.info("Delete Booking in progress.");
		boolean result = true;
		try {
			Booking b = bookingRepo.findById(id).orElse(null);
			b.setDeleted(true);
			bookingRepo.save(b);
		} catch (Exception e) {
			result = false;
			throw new BookingServiceException("Error while deleting booking.", e);
		}
		return result;
	}

}
