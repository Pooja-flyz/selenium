package junitpkg;

import java.net.HttpURLConnection;
import java.net.URI;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class ResponseCode {
	
	ChromeDriver driver;
	
	@BeforeEach
	public void setup()
	{
		
		driver= new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
	}
	@Test
	public void test() throws Exception
	{
		String link = driver.getCurrentUrl();
		
		URI obj = new URI(link);
		HttpURLConnection cnt = (HttpURLConnection) obj.toURL().openConnection();
		int code = cnt.getResponseCode();
		
		System.out.println(code);
		
		if (code == 200)
		{
			System.out.println("successful @200 response ");
		}
		else
		{
			System.out.println("failed @"+code);
		}
	}
	
	
	
	
}
