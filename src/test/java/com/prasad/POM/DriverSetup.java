package com.prasad.POM;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class DriverSetup {

	public static WebDriver driver;

	public static void startBrowser() {
		driver = new EdgeDriver();
		driver.manage().window().maximize();
		driver.get("https://javabykiran.com/liveproject/index.html");
		
	}

	public static void closeBrowser() {
		driver.quit();
	}
}