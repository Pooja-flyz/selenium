package junitpkg;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.chrome.ChromeDriver;

public class JunitDemo {
	
	static ChromeDriver driver; 

	@BeforeAll
	public static void setUp()
	{
		driver = new ChromeDriver();
	}
	
	
	
	@BeforeEach
	public void urlloading()
	{
//		driver = new ChromeDriver();
		driver.get("https://www.google.com");
	}
	
	@Test
	public void titleVerification()
	{
		String actual = driver.getTitle();
		String Expected = "google";
		if(actual.equals(Expected))
		{
			System.out.println("Pass");
		}
		else
		{
			System.out.println("Fail");
		}
	}
		
	@Test	
	public void textVerification()
	{
		String src = driver.getPageSource();
		if (src.contains("Gmail"))
		{
			System.out.println("Pass");
		}
		else
		{
			System.out.println("Fail");
		}
	}
		
	@AfterEach
	public void aftereachmethod()
	{
		System.out.println("report");
	}
	
	@AfterAll
	public static void tearDown()
	{
		driver.quit();
	}
	
}

