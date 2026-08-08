package junitpkg;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class TagName1 {

	ChromeDriver driver;
	
	
	@BeforeEach
	public void setup()
	{
		driver = new ChromeDriver();
		driver.get("https://keralaproperty.in/member/login/");
	}
	
	
	@Test
	public void link()
	{
	List <WebElement> links = driver.findElements(By.tagName("a"));
	System.out.println("Total number of Links : "+links.size());
	
	for(WebElement e :links)
	{
		String url = e.getAttribute("href");
		String text = e.getText();
		System.out.println(url+"    ------>     "+text);
	}
	
	}
}
