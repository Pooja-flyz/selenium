package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FileUpload {
	

ChromeDriver driver;
	
	@BeforeClass
	public void setup()
	
	{
		driver = new ChromeDriver();
		System.out.println("Browser opened");
		
	}
	
	
	@BeforeMethod
	public void guru99()
	{
		driver.get("https://demo.guru99.com/test/upload/");	 
	}

	
	@Test
	public void upload()
	{
		WebElement flink = driver.findElement(By.xpath("//*[@id=\"uploadfile_0\"]"));
		flink.sendKeys("C:\\Users\\pooja\\OneDrive\\Documents\\Pooja_DOC\\paintings\\MY PAINTINGS\\paint7.png");
		driver.findElement(By.id("terms")).click();
		driver.findElement(By.id("submitbutton")).click();
	}
	
}
