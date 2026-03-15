package com.palmtree.booking.tables;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import com.palmtree.booking.enums.RateGrantee;
import com.palmtree.booking.enums.RateTypes;

@Entity
@Table(name = "rates")
public class Rates implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long Id;

	@Column(name = "type", nullable = false)
	@Enumerated(EnumType.STRING)
	private RateTypes type;

	@Column(name = "grantee", nullable = false)
	@Enumerated(EnumType.STRING)
	private RateGrantee grantee;

	@Column(name = "price", nullable = false)
	private double price;

	@Column(name = "gst", nullable = true)
	private double gst;

	@Column(name = "other_tax", nullable = true)
	private double otherTax;

	@Column(name = "unit", nullable = false)
	private int unit;

	public Long getId() {
		return Id;
	}

	public void setId(Long id) {
		Id = id;
	}

	public RateTypes getType() {
		return type;
	}

	public void setType(RateTypes type) {
		this.type = type;
	}

	public RateGrantee getGrantee() {
		return grantee;
	}

	public void setGrantee(RateGrantee grantee) {
		this.grantee = grantee;
	}

	public double getPrice() {
		return price;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public double getGst() {
		return gst;
	}

	public void setGst(double gst) {
		this.gst = gst;
	}

	public double getOtherTax() {
		return otherTax;
	}

	public void setOtherTax(double otherTax) {
		this.otherTax = otherTax;
	}

	public int getUnit() {
		return unit;
	}

	public void setUnit(int unit) {
		this.unit = unit;
	}

	@Override
	public String toString() {
		return "Rates [Id=" + Id + ", type=" + type + ", grantee=" + grantee + ", price=" + price + ", gst=" + gst
				+ ", otherTax=" + otherTax + ", unit=" + unit + "]";
	}
}
