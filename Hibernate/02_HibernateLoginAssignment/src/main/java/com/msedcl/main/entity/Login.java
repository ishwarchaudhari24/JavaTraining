package com.msedcl.main.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;


@Entity
@Table(name="Login_details")
public class Login
{
	@Id
	@Column(name = "login_id", length = 20, nullable = false)
	private String loginId;
	
	@Column(name = "password", length = 20, nullable = false)
	private String password;
	
	private int invalid_login_count;	
	private int max_invalid_login_count;
	private String status_cd;
	
	
	public Login() {
		// TODO Auto-generated constructor stub
	}


	public Login(String loginId, String password, int invalid_login_count, int max_invalid_login_count,
			String status_cd) {
		super();
		this.loginId = loginId;
		this.password = password;
		this.invalid_login_count = invalid_login_count;
		this.max_invalid_login_count = max_invalid_login_count;
		this.status_cd = status_cd;
	}


	public String getLoginId() {
		return loginId;
	}


	public void setLoginId(String loginId) {
		this.loginId = loginId;
	}


	public String getPassword() {
		return password;
	}


	public void setPassword(String password) {
		this.password = password;
	}


	public int getInvalid_login_count() {
		return invalid_login_count;
	}


	public void setInvalid_login_count(int invalid_login_count) {
		this.invalid_login_count = invalid_login_count;
	}


	public int getMax_invalid_login_count() {
		return max_invalid_login_count;
	}


	public void setMax_invalid_login_count(int max_invalid_login_count) {
		this.max_invalid_login_count = max_invalid_login_count;
	}


	public String getStatus_cd() {
		return status_cd;
	}


	public void setStatus_cd(String status_cd) {
		this.status_cd = status_cd;
	}


	@Override
	public String toString() {
		return "Login [loginId=" + loginId + ", password=" + password + ", invalid_login_count=" + invalid_login_count
				+ ", max_invalid_login_count=" + max_invalid_login_count + ", status_cd=" + status_cd + "]";
	}
	
	
	
}
