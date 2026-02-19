package com.prasad.POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginActions {
	
	WebDriver driver;

	public LoginActions(WebDriver driver) {
		super();
		this.driver = driver;
	}
	
	public void enterUsername(String username) {
		driver.findElement(By.id("email")).clear();
		driver.findElement(By.id("email")).sendKeys(username);
	}
	
	public void enterPassword(String password) {
		driver.findElement(By.id("password")).clear();
		driver.findElement(By.id("password")).sendKeys(password);
	}
	
	public void clickLogin() { 
        driver.findElement(By.xpath("//*[@id=\"form\"]/div[3]/div/button")).click(); 
        
    } 
	
	 public String passwordErrorMessage() { 
	        return driver.findElement(By.id("password_error")).getText(); 
	    } 
	 
	 public String userErrorMessage() { 
	        return driver.findElement(By.id("email_error")).getText(); 
	    } 
	 
	 
	  //Need to clear which locator is usefull here 
	 public boolean isDashboardDisplayed() { 
	        return driver.getCurrentUrl().contains("dashboard");
	    } 
	
	  public void login(String username, String password) { 
	        enterUsername(username); 
	        enterPassword(password); 
	        clickLogin(); 
	    }

}
