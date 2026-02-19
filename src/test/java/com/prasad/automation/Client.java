package com.prasad.automation;

public class Client {
public static void main(String[] args) throws Exception {
	LoginTest lt = new LoginTest();
	
	lt.openBrowser();
	
	lt.invalidLogin();
}
}
