package junitpkg;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DemoAlertHandling {
	
	ChromeDriver driver;
	
	@BeforeEach
	public void setup()
	{ 
		
		driver = new ChromeDriver();
		driver.get("https://demo.automationtesting.in/Alerts.html");
		
	}
	
	
	@Test
	public void demo()
	{
//		WebElement ok = driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/ul/li[1]/a"));
		
		WebElement alert = driver.findElement(By.xpath("//*[@id=\"OKTab\"]/button"));
		alert.click();
		
		Alert a1 = driver.switchTo().alert();
		String alerttxt = a1.getText();
		a1.accept();
		
		
		
		WebElement con = driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/ul/li[2]/a"));
		con.click();
		WebElement confirm = driver.findElement(By.xpath("//*[@id=\"CancelTab\"]/button"));
		confirm.click();
		
		Alert c1 = driver.switchTo().alert();
		String confirmtxt = c1.getText();
		c1.dismiss();
		
		
		
		WebElement textbox = driver.findElement(By.xpath("/html/body/div[1]/div/div/div/div[1]/ul/li[3]/a"));
		textbox.click();
		WebElement prompt = driver.findElement(By.xpath("//*[@id=\"Textbox\"]/button"));
		prompt.click();
		
		Alert p1 = driver.switchTo().alert();
		String prompttxt = p1.getText();
		prompt.sendKeys("hi");
		System.out.println("alert text: "+prompttxt);
//		a3.dismiss();
		p1.accept();
		
	}

}
