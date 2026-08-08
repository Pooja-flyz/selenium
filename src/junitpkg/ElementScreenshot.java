package junitpkg;

import java.io.File;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.io.FileHandler;


public class ElementScreenshot {
	
	EdgeDriver driver;
	
	@BeforeEach
	public void setup()
	{ 
		
		driver = new EdgeDriver();
		driver.get("file:///C:/Users/pooja/OneDrive/Desktop/JavaPrograms/Mini_alert_form.html");
		
	}
	
	@Test
	public void test() throws Exception
	{

	WebElement button = driver.findElement(By.xpath("/html/body/input[1]"));
	File src = button.getScreenshotAs(OutputType.FILE);
	FileHandler.copy(src, new File("./Screenshot//buttonscrnsht.png"));
	}
	
}
