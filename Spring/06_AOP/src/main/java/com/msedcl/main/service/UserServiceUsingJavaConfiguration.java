package com.msedcl.main.service;

import org.springframework.stereotype.Service;


public class UserServiceUsingJavaConfiguration {
	public void createUser(String name) {
		System.out.println("User Created Using Java Configuration :: " + name);
	}
}
