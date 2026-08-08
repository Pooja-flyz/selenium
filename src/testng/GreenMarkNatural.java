package testng;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class GreenMarkNatural {
	
	
	WebDriver grn_driver;
	
	@BeforeClass
	public void Setup()
	{
		grn_driver = new ChromeDriver();
		grn_driver.get("https://www.greenmarknatural.com/");
		
		
		
	}
	
	@Test(priority = 1)
	public void product()
	{
		WebDriverWait wait = new WebDriverWait(grn_driver,Duration.ofSeconds(20));
		
		WebElement srch = grn_driver.findElement(By.xpath("//*[@id=\"srchtxtsticky\"]"));
		srch.sendKeys("Shampoo",Keys.ENTER);

		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"productdiv\"]/div[1]/a/div/div[2]/div/div/img"))).click();
		

		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"add-btns-section\"]/div[1]/div/div/div[1]/button/div"))).click();
		
		WebElement btn  = grn_driver.findElement(By.xpath("//*[@id=\"add-btns-section\"]/div[1]/div/div/div[1]/button/span/span[2]"));
		String actual = btn.getText();
//		System.out.println(btn.getText());
		
		String expected = "GO TO CART";
		Assert.assertEquals(actual, expected,"verified that button change to 'GO TO CART ' from 'ADD TO CART'");
		
		
		
	}
	
	@Test(priority = 2)
	public void cart()
	{
		WebDriverWait wait = new WebDriverWait(grn_driver,Duration.ofSeconds(10));
		boolean enablecart = grn_driver.findElement(By.xpath("//*[@id=\"crt-btn-onscroll\"]")).isEnabled();
		Assert.assertTrue(enablecart, "Cart Button is enable");
		
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[@id=\"crt-btn-onscroll\"]"))).click();
		
		WebElement qnty = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"btn-2224130810\"]")));
		qnty.click();
		
		WebElement option = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"dropdown-option-3\"]")));
		option.click();
		

		grn_driver.findElement(By.xpath("//*[@id=\"app\"]/div/div[7]/div/div/div/div/section[1]/section/div/div/div/div/div[4]/div/a/button")).click();
		

	}
	
	@Test(priority = 3)
	public void menubar()
	{
//		WebDriverWait wait = new WebDriverWait(grn_driver,Duration.ofSeconds(10));
//		List <WebElement> menu  = (List<WebElement>) wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id=\"menuLinkName\"]")));
		
		List <WebElement> menu = grn_driver.findElements(By.xpath("//*[@id=\"menuLinkName\"]"));
		for(WebElement m : menu)
		{
			System.out.println(m.getText());
		}
		
		List <WebElement> links = grn_driver.findElements(By.tagName("a"));
		System.out.println("Total number of Links : "+links.size());
		
		for(WebElement elt :links)
		{
			String link = elt.getAttribute("href");
 
			System.out.println(link);
		}
	}

}


