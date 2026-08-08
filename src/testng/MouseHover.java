package testng;

import java.time.Duration;
import java.util.concurrent.locks.Condition;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class MouseHover {
	
	  private static final String Excepted = null;
	  WebDriver driver;

	    @BeforeClass
	    public void setUp() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://www.ebay.com/");
	    }
	    

	    

	    @Test
	    public void HoverEbay() 
	    {
//	    	Thread.sleep(2000);
//	    	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));//implicity wait
	    	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
	    	
	    	WebElement hoverEle = driver.findElement(By.xpath("//*[@id=\"vl-flyout-nav\"]/ul/li[4]/a/span"));
	    	
	    	
	    	Actions act = new Actions(driver);
	    	act.moveToElement(hoverEle).perform();
	    	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"vl-flyout-nav\"]/ul/li[4]/div[2]/div[1]/nav[1]/ul/li[2]/a"))).click();
	    	
//	    	driver.findElement(By.xpath("//*[@id=\"vl-flyout-nav\"]/ul/li[4]/div[2]/div[1]/nav[1]/ul/li[2]/a")).click();
//	    	act.doubleClick().perform();
	    	
	    }
}
