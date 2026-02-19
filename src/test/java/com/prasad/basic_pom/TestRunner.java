package com.prasad.basic_pom;

public class TestRunner {
	
	public static void main(String[] args) {
		 DriverSetup.initializeDriver(); 
		
		LoginPage lp = new LoginPage(DriverSetup.driver);
		LoginTest lt = new LoginTest(lp);
		
		lt.validLogin();
		
	}

}
