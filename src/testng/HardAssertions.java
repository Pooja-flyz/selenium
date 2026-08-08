package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class HardAssertions {

	WebDriver driver;

	
    @BeforeClass
    public void setUp() {
    	
        driver = new ChromeDriver();
        driver.get("https://keralaproperty.in/");
        driver.manage().window().maximize();
    }
   @Test
   public void TitleVerification()
   {
	   String act = driver.getTitle();
	   String exp = "Kerala Property ";
	   
	   Assert.assertEquals(act, exp);
	   System.out.println("won");
   }
   @Test
   public void Button()
   {
	  boolean btn =  driver.findElement(By.xpath("//*[@id=\"exTab1\"]/ul/li[1]/a")).isEnabled();
	  Assert.assertTrue(btn,"Enabled");
	   
   }

}
