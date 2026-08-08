package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class SoftAssertions {
WebDriver driver;

	
    @BeforeClass
    public void setUp() {
    	
        driver = new ChromeDriver();
        driver.get("https://keralaproperty.in/");
//        driver.manage().window().maximize();
    }
   @Test
   public void Verification()
   {
	   SoftAssert soft = new  SoftAssert();
	   String act = driver.getTitle();
	   String exp = "Kerala Property ";
	   
	   soft.assertEquals(act, exp,"failed");
	   
	   boolean btn =  driver.findElement(By.xpath("//*[@id=\"exTab1\"]/ul/li[1]/a")).isEnabled();
		  Assert.assertTrue(btn,"Enabled");
		  System.out.println("won");
		   
		  soft.assertAll();
   }
  


}
