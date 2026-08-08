package junitpkg;

import java.net.HttpURLConnection;
import java.net.URI;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ResponseCodeLinks {
	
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
		
		for(WebElement elt :links)
		{
			String link = elt.getAttribute("href");
 
			verify(link);
		}
	}


	private void verify(String link)
	{
	try
	{
		URI obj = new URI(link);
		HttpURLConnection cnt = (HttpURLConnection) obj.toURL().openConnection();
		int code = cnt.getResponseCode();
		if(code == 200)
		{
			System.out.println(link+ "  successfull  "+code);
		}
		else if(code == 404)
		{
			System.out.println(link+ "  Broken Link  "+code);
			
		}
		else {
			System.out.println(link+"  "+code);
		}
		
		
	}
		
	catch(Exception e)
	{
		System.out.println(e.getMessage());
	}
		
		
		
	}
	

	

}
