package com.palmtree.booking.dtos;

import java.time.LocalDateTime;

import com.palmtree.booking.tables.Booking;

public class BookingDto {

	private long id;

	private String uid;

	private LocalDateTime checkIn;

	private LocalDateTime checkOut;

	private int adultCount;

	private int minorCount;

	private String guestName;

	private Booking data;
	
	private String reportType;

	public BookingDto() {
		super();
	}

	public BookingDto(Booking data) {
		super();
		this.data = data;
		this.setUid(this.data.getUniqueId());
	}

	public long getId() {
		return id;
	}

	public void setId(long id) {
		this.id = id;
	}

	public String getUid() {
		return uid;
	}

	public void setUid(String uid) {
		this.uid = uid;
	}

	public LocalDateTime getCheckIn() {
		return checkIn;
	}

	public void setCheckIn(LocalDateTime checkIn) {
		this.checkIn = checkIn;
	}

	public LocalDateTime getCheckOut() {
		return checkOut;
	}

	public void setCheckOut(LocalDateTime checkOut) {
		this.checkOut = checkOut;
	}

	public int getAdultCount() {
		return adultCount;
	}

	public void setAdultCount(int adultCount) {
		this.adultCount = adultCount;
	}

	public int getMinorCount() {
		return minorCount;
	}

	public void setMinorCount(int minorCount) {
		this.minorCount = minorCount;
	}

	public String getGuestName() {
		return guestName;
	}

	public void setGuestName(String guestName) {
		this.guestName = guestName;
	}

	public Booking getData() {
		return data;
	}

	public void setData(Booking data) {
		this.data = data;
	}
	public String getReportType() {
		return reportType;
	}

	public void setReportType(String reportType) {
		this.reportType = reportType;
	}

	@Override
	public String toString() {
		return "BookingDto [id=" + id + ", uid=" + uid + ", checkIn=" + checkIn + ", checkOut=" + checkOut
				+ ", adultCount=" + adultCount + ", minorCount=" + minorCount + ", guestName=" + guestName + ", data="
				+ data + "]";
	}

}
