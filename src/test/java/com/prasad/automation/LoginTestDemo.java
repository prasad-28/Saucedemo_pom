package com.prasad.automation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class LoginTestDemo {
	
	public static void main(String[] args) throws Exception {

		WebDriver driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");

		WebElement username = driver.findElement(By.cssSelector("#user-name"));
		username.sendKeys("standard_user");
		System.out.println("Username Entered");

		WebElement password = driver.findElement(By.id("password"));
		password.sendKeys("secret_sauce");
		System.out.println("Password Entered");

		WebElement loginButton = driver.findElement(By.id("login-button"));
		loginButton.click();

		if (driver.getCurrentUrl().contains("inventory")) {
			System.out.println("Login Successful");
		} else {
			System.out.println("Login Failed");
		}

		System.out.println("Title Name : " + driver.getTitle());

		System.out.println("Current Url is : " + driver.getCurrentUrl());

		if (driver.getTitle().contains("Swag Labs")) {
			System.out.println("Title is Valid");
		} else {
			System.out.println("Title is Invalid");
		}
		Thread.sleep(3000);

		 
		 WebElement menuButton = driver.findElement(By.id("react-burger-menu-btn"));
		 
		 menuButton.click();
		 
		 System.out.println("Menu button opened");
		 
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		 
		 Thread.sleep(3000);
		 
		 
		 
		 
		WebElement logoutButton = driver.findElement(By.id("logout_sidebar_link"));
		
		logoutButton.click();
		
		System.out.println("logout Successfully");
		
		
		driver.quit();
		
		System.out.println("Browser Closed");

	}
	


}


