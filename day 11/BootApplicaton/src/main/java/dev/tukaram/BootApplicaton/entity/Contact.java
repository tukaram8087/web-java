package dev.tukaram.BootApplicaton.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
@Entity
@Table(name ="contact")
public class Contact {

	@Id
	@Column(name ="contactid")
	private int contactId;
	 
	@Column(name = "contactname")
    private String contactName;

    public int getContactId() {
		return contactId;
	}

	public void setContactId(int contactId) {
		this.contactId = contactId;
	}

	public String getContactName() {
		return contactName;
	}

	public void setContactName(String contactName) {
		this.contactName = contactName;
	}

	public String getContactAddress1() {
		return contactAddress1;
	}

	public void setContactAddress1(String contactAddress1) {
		this.contactAddress1 = contactAddress1;
	}

	public String getContactAddress2() {
		return contactAddress2;
	}

	public void setContactAddress2(String contactAddress2) {
		this.contactAddress2 = contactAddress2;
	}

	public String getContactEmail() {
		return contactEmail;
	}

	public void setContactEmail(String contactEmail) {
		this.contactEmail = contactEmail;
	}

	public String getContactMobile() {
		return contactMobile;
	}

	public void setContactMobile(String contactMobile) {
		this.contactMobile = contactMobile;
	}

	public String getContactPincode() {
		return contactPincode;
	}

	public void setContactPincode(String contactPincode) {
		this.contactPincode = contactPincode;
	}

	@Column(name = "contactaddress1")
    private String contactAddress1;

    @Column(name = "contactaddress2")
    private String contactAddress2;

    @Column(name = "email")
    private String contactEmail;

    @Column(name = "mobile")
    private String contactMobile;

    @Column(name = "pincode")
    private String contactPincode;
    
}
