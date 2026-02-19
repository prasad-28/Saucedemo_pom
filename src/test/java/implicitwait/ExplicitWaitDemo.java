package implicitwait;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ExplicitWaitDemo {
public static void main(String[] args) {
	WebDriver driver = new EdgeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.hyrtutorials.com/p/waits-demo.html");
//	 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
	driver.findElement(By.id("btn1")).click();
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
  wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("txt1"))).sendKeys("Explicit Wait");
//	driver.findElement(By.id("txt1")).sendKeys("Prasad");
	 System.out.println("Explisit wait");
	 
  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(40));
 	driver.findElement(By.id("btn2")).click();
 	driver.findElement(By.id("txt2")).sendKeys("IMplicit wait");
 	
//	driver.findElement(By.id("btn2")).click();
//	WebDriverWait wait2 = new WebDriverWait(driver, Duration.ofSeconds(40));
//    wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("txt2"))).sendKeys("Panchal");
//    System.out.println("Exlisit Wait2");
	
}
}
