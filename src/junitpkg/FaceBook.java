package junitpkg;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class FaceBook {
	
	static ChromeDriver driver ;
	
	@BeforeAll
	public static void setup()
	{
		ChromeDriver driver = new ChromeDriver();
	}

	@BeforeEach
	public void fbUrlLoading()
	{
		driver.get("https://www.facebook.com");
		
	}
	@Test
	public void titleVerification()
	{
		String actual = driver.getTitle();
		String expected = "Facebook";
		
		if (actual.equals(expected))
		{
			System.out.println("Passed");
		}
		else
		{
			System.out.println("Failed in verification ");
		}
	}
	
	@Test
	public void textVerification()
	{
		String src = driver.getPageSource();
		if (src.contains("login"))
		{
			System.out.println("login verified");
			
		}
		else
		{
			System.out.println("Failed");
		}
	}
	@AfterEach
	public void afterMethod()
	{
		System.out.println("test finished");
	}
	
}
