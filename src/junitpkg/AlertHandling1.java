package junitpkg;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;


public class AlertHandling1 {
	EdgeDriver driver;
	
	@BeforeEach
	public void setup()
	
	{
		driver = new EdgeDriver();
		driver.get("file:///C:/Users/pooja/OneDrive/Desktop/JavaPrograms/Mini_alert_form.html");
	}
	
	
	@Test
	public void testform()
	{
		WebElement form = driver.findElement(By.xpath("//input[@value='Display alert box']"));
		form.click();
		
		Alert a = driver.switchTo().alert();
		String alerttxt = a.getText();
		a.accept();
//		a.dismiss();
		System.out.println("Alert text is: "+alerttxt);
		WebElement fname = driver.findElement(By.xpath("//input[@name='firstname']"));
		fname.sendKeys("kiki");
		WebElement lname = driver.findElement(By.xpath("//input[@name='lastname']"));
		lname.sendKeys("pipi");
	}
	

}
