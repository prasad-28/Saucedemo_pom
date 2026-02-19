package com.prasad.basic_pom;

public class LoginTest {
	
	LoginPage login;

	public LoginTest(LoginPage login) {
		this.login = login;
	}
	
	public void validLogin() {
		login.login("standard_user", "secret_sauce");
		
		if (login.verifyPage()) {
			System.out.println("Login executed successfully");
			
		} else {
			System.out.println("Login failed");
		}
	}

}
