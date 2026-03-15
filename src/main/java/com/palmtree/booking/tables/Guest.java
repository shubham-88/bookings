package com.palmtree.booking.tables;

import java.io.Serializable;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.palmtree.booking.enums.MealPlan;

@Entity
@Table(name = "guest")
public class Guest implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "name", nullable = false)
	private String name;

	@Column(name = "contact", nullable = false)
	private String contactNo;

	@Column(name = "check_in_date", columnDefinition = "DATE")
	private LocalDateTime checkInDate;

	@Column(name = "check_in_time", columnDefinition = "TIME")
	private LocalDateTime checkInTime;

	@Column(name = "check_out_date", columnDefinition = "DATE")
	private LocalDateTime checkOutDate;

	@Column(name = "check_out_time", columnDefinition = "TIME")
	private LocalDateTime checkOutTime;

	@Column(name = "adult_count", nullable = false)
	private int adultCount;

	@Column(name = "minor_count", nullable = true)
	private int minorCount;

	@Column(name = "meal_plan", nullable = false)
	@Enumerated(EnumType.STRING)
	private MealPlan mealPlan;

	@Column(name = "duration_of_stay", nullable = false)
	private int durationOfStay;

	@Column(name = "arrival_details", nullable = false)
	private String arrivalDetails;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getContactNo() {
		return contactNo;
	}

	public void setContactNo(String contactNo) {
		this.contactNo = contactNo;
	}

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
	public LocalDateTime getCheckInDate() {
		return checkInDate;
	}

	public void setCheckInDate(LocalDateTime checkInDate) {
		this.checkInDate = checkInDate;
	}

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
	public LocalDateTime getCheckInTime() {
		return checkInTime;
	}

	public void setCheckInTime(LocalDateTime checkInTime) {
		this.checkInTime = checkInTime;
	}

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
	public LocalDateTime getCheckOutDate() {
		return checkOutDate;
	}

	public void setCheckOutDate(LocalDateTime checkOutDate) {
		this.checkOutDate = checkOutDate;
	}

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
	public LocalDateTime getCheckOutTime() {
		return checkOutTime;
	}

	public void setCheckOutTime(LocalDateTime checkOutTime) {
		this.checkOutTime = checkOutTime;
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

	public MealPlan getMealPlan() {
		return mealPlan;
	}

	public void setMealPlan(MealPlan mealPlan) {
		this.mealPlan = mealPlan;
	}

	public int getDurationOfStay() {
		return durationOfStay;
	}

	public void setDurationOfStay(int durationOfStay) {
		this.durationOfStay = durationOfStay;
	}

	public String getArrivalDetails() {
		return arrivalDetails;
	}

	public void setArrivalDetails(String arrivalDetails) {
		this.arrivalDetails = arrivalDetails;
	}

	@Override
	public String toString() {
		return "Guest [id=" + id + ", name=" + name + ", contactNo=" + contactNo + ", checkInDate=" + checkInDate
				+ ", checkInTime=" + checkInTime + ", checkOutDate=" + checkOutDate + ", checkOutTime=" + checkOutTime
				+ ", adultCount=" + adultCount + ", minorCount=" + minorCount + ", mealPlan=" + mealPlan
				+ ", durationOfStay=" + durationOfStay + ", arrivalDetails=" + arrivalDetails + "]";
	}

}
