package com.prasad.basic_pom;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

	WebDriver driver;

	public LoginPage(WebDriver driver) {
		this.driver = driver;
	}

	public void enterUsername(String username) {
		driver.findElement(By.id("user-name")).clear();
		driver.findElement(By.id("user-name")).sendKeys(username);
	}

	public void enterPassword(String password) {
		driver.findElement(By.id("password")).clear();
		driver.findElement(By.id("password")).sendKeys(password);
	}

	public void loginClick() {
		driver.findElement(By.id("login-button")).click();
	}

	public boolean verifyPage() {
		return driver.getCurrentUrl().contains("inventory");
	}

	public void login(String username, String password) {
		enterUsername(username);
		enterPassword(password);
		loginClick();

	}
}
