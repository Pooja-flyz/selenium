package testng;


import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class login_TestNG {
	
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
		driver.get("https://keralaproperty.in/member/login/");	 
	}
	
	
	
	@Parameters({"ln","lp"})
	@Test
	public void login(String ln, String lp)
	{
		WebElement username = driver.findElement(By.id("ulogin"));
		username.sendKeys(ln);
		WebElement password =  driver.findElement(By.name("upass"));
		password.sendKeys(lp);
	}
	
	

}
