package junitpkg;

import java.io.File;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class Screenshot {
	
	ChromeDriver driver;
	
	@BeforeEach
	public void setup()
	{ 
		
		driver = new ChromeDriver();
		driver.get("file:///C:/Users/pooja/OneDrive/Desktop/JavaPrograms/Mini_alert_form.html");
		
	}
	
	@Test
	public void test() throws Exception
	{
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(src, new File("E://errorscreenshot.png"));
	}
	
	
	
	

}
