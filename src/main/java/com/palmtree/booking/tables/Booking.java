package com.palmtree.booking.tables;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "booking")
public class Booking extends AbstractEntity {

	private static final long serialVersionUID = 1L;

	@Column(name = "unique_id", nullable = false)
	private String uniqueId;

	@OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JoinColumn(name = "agency_id", referencedColumnName = "id")
	private TravelAgency agency;

	@OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	@JoinColumn(name = "guest_id", referencedColumnName = "id")
	private Guest guest;

	@OneToMany(cascade = CascadeType.ALL, fetch = FetchType.LAZY, orphanRemoval = true)
	@JoinColumn(name = "booking_id")
	private List<Rates> rates = new ArrayList<Rates>();

	@Column(name = "is_deleted", nullable = false)
	private boolean isDeleted;

	@Column(name = "paid_amount", nullable = false)
	private double paidAmount;

	@Column(name = "hotel_name", nullable = false)
	private String hotelName;

	@Column(name = "hotel_address", nullable = false)
	private String hotelAddress;

	@Column(name = "destination", nullable = false)
	private String destination;

	public String getUniqueId() {
		return uniqueId;
	}

	public void setUniqueId(String uniqueId) {
		this.uniqueId = uniqueId;
	}

	public TravelAgency getAgency() {
		return agency;
	}

	public void setAgency(TravelAgency agency) {
		this.agency = agency;
	}

	public Guest getGuest() {
		return guest;
	}

	public void setGuest(Guest guest) {
		this.guest = guest;
	}

	public List<Rates> getRates() {
		return rates;
	}

	public void setRates(List<Rates> rates) {
		this.rates = rates;
	}

	public boolean isDeleted() {
		return isDeleted;
	}

	public void setDeleted(boolean isDeleted) {
		this.isDeleted = isDeleted;
	}

	public double getPaidAmount() {
		return paidAmount;
	}

	public void setPaidAmount(double paidAmount) {
		this.paidAmount = paidAmount;
	}

	public String getHotelName() {
		return hotelName;
	}

	public void setHotelName(String hotelName) {
		this.hotelName = hotelName;
	}

	public String getHotelAddress() {
		return hotelAddress;
	}

	public void setHotelAddress(String hotelAddress) {
		this.hotelAddress = hotelAddress;
	}

	public String getDestination() {
		return destination;
	}

	public void setDestination(String destination) {
		this.destination = destination;
	}

	@Override
	public String toString() {
		return "Booking [uniqueId=" + uniqueId + ", agency=" + agency + ", guest=" + guest + ", rates=" + rates
				+ ", isDeleted=" + isDeleted + "]";
	}
}
