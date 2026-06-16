package org.harsh.bootconrepo.dto;

public class ContactDTO {
	
	int id;
	
	String firstName;
	
	String lastName;
	
	String address1;
	
	String address2;
	
	String city;
	
	String pincode;
	
	String email;
	
	String mobile;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getAddress1() {
		return address1;
	}

	public void setAddress1(String address1) {
		this.address1 = address1;
	}

	public String getAddress2() {
		return address2;
	}

	public void setAddress2(String address2) {
		this.address2 = address2;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getPincode() {
		return pincode;
	}

	public void setPincode(String pincode) {
		this.pincode = pincode;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getMobile() {
		return mobile;
	}

	public void setMobile(String mobile) {
		this.mobile = mobile;
	}
	
	@Override
	public String toString()
	{
		return "ContactDTO [id= " + id + ", first name = " + firstName + ", last name = " + lastName + 
				", address1 = " + address1 + ", address2 = " + address2 + ", city = " + city
				+ ", pincode = " + pincode + ", email = " + email + ", mobile = " + mobile + "]";
	}

}
