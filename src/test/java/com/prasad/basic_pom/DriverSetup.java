package com.prasad.basic_pom;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class DriverSetup {

	public static WebDriver driver;

	public static void initializeDriver() {
		driver = new EdgeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
	}

	public void quiteBrowser() {
		driver.quit();
	}

}
