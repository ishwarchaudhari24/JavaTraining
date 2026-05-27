package com.msedcl.main.entity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name="user_details")
public class User 
{
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name="user_id")
	private int userId;
	
	@Column(name="name")
	private String name;
	
	//@OneToOne		//Foreign Key - One to One Relationship
	//@OneToOne(fetch = FetchType.EAGER)		//Foreign Key - One to One Relationship, FetchType default is EAGER .
	//@OneToOne(fetch = FetchType.LAZY)		//Foreign Key - One to One Relationship, FetchType default is EAGER .
	//@OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.PERSIST)		//Foreign Key - One to One Relationship, FetchType default is EAGER .
	//@OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.MERGE)		//Foreign Key - One to One Relationship, FetchType is MERGE hence can be update 'detached' object also.
	//@OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.REMOVE)		//Foreign Key - One to One Relationship, FetchType is MERGE hence can be update 'detached' object also.
	//@OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.DETACH)		//Foreign Key - One to One Relationship, FetchType is MERGE hence can be update 'detached' object also.
	@OneToOne(fetch = FetchType.LAZY, cascade = CascadeType.REFRESH)		//Foreign Key - One to One Relationship, FetchType is MERGE hence can be update 'detached' object also.
	@JoinColumn(name="address_id")		//Join Conditions
	private Address address;	//This is another entity Class object.
	
	public User() {
		// TODO Auto-generated constructor stub
	}

	public User(int userId, String name, Address address) {
		super();
		this.userId = userId;
		this.name = name;
		this.address = address;
	}

	public int getUserId() {
		return userId;
	}

	public void setUserId(int userId) {
		this.userId = userId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Address getAddress() {
		return address;
	}

	public void setAddress(Address address) {
		this.address = address;
	}

	@Override
	public String toString() {
		return "User [userId=" + userId + ", name=" + name + ", address=" + address + "]";
	}
	
	

}
