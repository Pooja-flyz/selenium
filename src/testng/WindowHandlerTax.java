package testng;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class WindowHandlerTax {


	
	    WebDriver driver;

	    @BeforeTest
	    public void setup() {

	        driver = new ChromeDriver();
	        driver.get("https://www.amazon.in/");
	    }
	    
	    @Test
	    public void test()
	    {
	    	Actions actions = new Actions(driver);
	    	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	    	driver.findElement(By.id("twotabsearchtextbox")).sendKeys("phone",Keys.ENTER);
	    	String  parentwindow = driver.getWindowHandle();
	    	WebElement lmnt = driver.findElement(By.xpath(("")));
	    	actions.scrollToElement(lmnt).perform();
	    	lmnt.click();
	    	Set<String>windowdetails = driver.getWindowHandles();
	    	for(String tab:windowdetails)
	    	{
	    		if(!tab.equalsIgnoreCase(parentwindow))
	    		{
	    			driver.switchTo().window(tab);
	    			WebElement lmnt1 = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@data-component-type='s-search-result'])[1]//h2/a")));
	    			actions.scrollToElement(lmnt1).perform();
	    			lmnt1.click();
	    		}
	    	}
	    	
	    	
	    	
	    	
	    }

//	    @Test
//	    public void addToCart() {
//
//	        // Search phone
//	        driver.findElement(By.id("twotabsearchtextbox")).sendKeys("Samsung");
//	        driver.findElement(By.id("nav-search-submit-button")).click();
//
//	        // Click first product
//	        driver.findElement(By.xpath(("//div[@data-component-type='s-search-result'])[1]//h2/a")).click();
//
//	        // Window Handler
//	        ArrayList<String> windows = new ArrayList<>(driver.getWindowHandles());
//	        driver.switchTo().window(windows.get(1));
//
//	        // Add to Cart
//	        driver.findElement(By.id("add-to-cart-button")).click();
//
//	        // Back to parent window (optional)
//	        driver.switchTo().window(windows.get(0));
//	    }
	
	
	
}
