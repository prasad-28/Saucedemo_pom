package com.prasad.automation;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class LoginTest {
	WebDriver driver;
//	WebElement userName;
//	WebElement password;
//	WebElement loginButton;

	void openBrowser() {
		driver = new EdgeDriver();

		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();

	}

	void validLogin() throws Exception {
		driver.findElement(By.id("user-name")).sendKeys("standard_user");

		driver.findElement(By.id("password")).sendKeys("secret_sauce");

		driver.findElement(By.id("login-button")).click();

//		String actualResult = driver.getCurrentUrl();
//		
//		String expectedResult = "https://www.saucedemo.com/inventory.html";
//		
//		if (actualResult .equals(expectedResult)) {
//			
//			System.out.println("Loging Successefully");
//			
//		} else {
//			
//			System.out.println("Login Failed");
//
//		}

		if (driver.getCurrentUrl().contains("inventory")) {
			System.out.println("Login Successfully tastcase passed");
		} else {
			System.out.println("login failed");
		}
		System.out.println("Tital :" + driver.getTitle());
		
		Thread.sleep(3000);
		


	}
	
	void invalidLogin(){
		
		//TestCase 1 Username and password invalid
		driver.findElement(By.id("user-name")).sendKeys("standard_user");

		System.out.println("Entered : Wrong username ");
		driver.findElement(By.id("password")).sendKeys("123345");
		System.out.println("Entered : Wrong Password ");
		driver.findElement(By.id("login-button")).click();
		System.out.println("Clicked : Login Button ");
		
		String expectedResult = "Epic sadface: Username and password do not match any user in this service";
		
		String errorText = driver.findElement(By.cssSelector("h3[data-test='error']")).getText();
		
//		System.out.println( "Error Text :" +errorText);
		
		if (errorText.equals(expectedResult)) {
			System.out.println("Invalid Login Test Case Passed");
		} else {
			
			System.out.println("Invalid Login Test Case Failed");

		}
		
		
	}
	
	
}
