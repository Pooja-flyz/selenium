package junitpkg;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpsthAmazon {

	ChromeDriver driver;
	
	@BeforeEach
	public void setup()
	{
		driver = new ChromeDriver();
		driver.get("https://www.amazon.in/"); 
	}
	
	@Test
	public void search() throws InterruptedException
	{
		Thread.sleep(2000);
//		WebElement searchfield = driver.findElement(By.id("twotabsearchtextbox"));
		WebElement searchfield = driver.findElement(By.xpath("//input[@id=\"twotabsearchtextbox\"]"));
		searchfield.sendKeys("Books",Keys.ENTER);
		
		WebElement clickbestseller = driver.findElement(By.xpath("//*[@id='nav-xshop']/ul/li[4]/div"));
		clickbestseller.click();
		
		WebElement clickhello = driver.findElement(By.id("nav-link-accountList-nav-line-1"));
		clickhello.click();
		
		WebElement mailfield =driver.findElement(By.id("ap_email_login"));
		mailfield.sendKeys("!jkh9889.kjhk");
		mailfield.click();
			
		driver.navigate().back();
		
//		WebElement cartoption = driver.findElement(By.xpath("//*[@id =\"nav-cart-count\"]/span"));
		WebElement cartoption = driver.findElement(By.id("nav-cart-text-container"));
		cartoption.click();
		
//		WebElement hamburgoption = driver.findElement(By.xpath("//*[@id=\"nav-main\"]/div/a/span"));
		WebElement hamburgoption = driver.findElement(By.id("nav-hamburger-menu"));
		hamburgoption.click();
		
		
		
	}

}
