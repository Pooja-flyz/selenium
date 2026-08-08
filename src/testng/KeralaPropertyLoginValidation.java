package testng;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class KeralaPropertyLoginValidation {
//	https://keralaproperty.in/member/myhome/
	
	
	  WebDriver driver;

	    @BeforeClass
	    public void setUp() {
	        driver = new ChromeDriver();
	     
	        driver.get("https://keralaproperty.in/member/login/");
	        driver.manage().window().maximize();
	    }
	    
	    @Test
	    public void loginkerala()
	    {
	    	
	    	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
	    	WebElement user = driver.findElement(By.xpath("//*[@id=\"ulogin\"]"));
	    	user.sendKeys("kiki@gmail.com");
	    	WebElement pass = driver.findElement(By.xpath("//*[@id=\"upass\"]"));
	    	pass.sendKeys("12345");
	    	driver.findElement(By.xpath("//*[@id=\"sub_logbtn\"]")).click();
	    	String exp_url= "//	https://keralaproperty.in/member/myhome/";
	    	wait.until(ExpectedConditions.urlToBe(exp_url));
	    	
	    	
//	    	String actual_url = driver.getCurrentUrl();
//	    	String expected_url = "//https://keralaproperty.in/member/myhome/";
//	    	if(actual_url.equals(expected_url))
//	    	{
//	    		System.out.println("pass");
//	    	}

	    	
	    }
}
