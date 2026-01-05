package com.codegnan.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UserDto {
private Integer userId;
private String fname;
private String lname;
private String emailAddress;
private String phone;
public UserDto() {
	super();
	// TODO Auto-generated constructor stub
}
public UserDto(Integer userId, String fname, String lname, String emailAddress, String phone) {
	super();
	this.userId = userId;
	this.fname = fname;
	this.lname = lname;
	this.emailAddress = emailAddress;
	this.phone = phone;
}
public Integer getUserId() {
	return userId;
}
public void setUserId(Integer userId) {
	this.userId = userId;
}
public String getFname() {
	return fname;
}
public void setFname(String fname) {
	this.fname = fname;
}
public String getLname() {
	return lname;
}
public void setLname(String lname) {
	this.lname = lname;
}
public String getEmailAddress() {
	return emailAddress;
}
public void setEmailAddress(String emailAddress) {
	this.emailAddress = emailAddress;
}
public String getPhone() {
	return phone;
}
public void setPhone(String phone) {
	this.phone = phone;
}

}