package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class ButtonVerification {

ChromeDriver driver;
	
	@BeforeClass
	public void setup()
	
	{
		driver = new ChromeDriver();
		System.out.println("Browser opened");
		
	}
	
	
	@BeforeMethod
	public void keralaproperty()
	{
		driver.get("https://register.rediff.com/register/register.php?FormName=user_details");	 
	}
	
	
	@Parameters("s1")
	@Test
	public void verification(String s)
	{
		WebElement button = driver.findElement(By.xpath("/html/body/div[2]/div[2]/form/div/div[4]/input"));
		String s1 = button.getAttribute("value");
		
		if (s1.contains("Check availability"))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("Fail");
		}
	}
	
}
