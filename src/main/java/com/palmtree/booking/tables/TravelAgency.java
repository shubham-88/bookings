package com.palmtree.booking.tables;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "agency")
public class TravelAgency implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(name = "agent_name", nullable = false)
	private String agentName;

	@Column(name = "contact", nullable = false)
	private String contact;

	@Column(name = "email", nullable = false)
	private String email;

	@Column(name = "agency_name", nullable = false)
	private String agencyName;

	@Column(name = "address", nullable = false)
	private String address;

	@Column(name = "gst", nullable = true)
	private String gst;

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getAgentName() {
		return agentName;
	}

	public void setAgentName(String agentName) {
		this.agentName = agentName;
	}

	public String getContact() {
		return contact;
	}

	public void setContact(String contact) {
		this.contact = contact;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getAgencyName() {
		return agencyName;
	}

	public void setAgencyName(String agencyName) {
		this.agencyName = agencyName;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public String getGst() {
		return gst;
	}

	public void setGst(String gst) {
		this.gst = gst;
	}

	@Override
	public String toString() {
		return "TravelAgency [id=" + id + ", agentName=" + agentName + ", contact=" + contact + ", email=" + email
				+ ", agencyName=" + agencyName + ", address=" + address + ", gst=" + gst + "]";
	}
	
}
