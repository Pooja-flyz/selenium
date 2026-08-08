package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class Grouping_TestNG {
	
	ChromeDriver driver;
	
	@BeforeClass(alwaysRun=true)
	
	public void setup()
	{
		driver = new ChromeDriver();
		
	}
	
	
	@BeforeMethod(alwaysRun=true)
	public void urlloading()
	{

		System.out.println("welcome");
	}

	
	@Test(groups = {"regression"})
	public void test1()
	{

			System.out.println("----------------------------test 1");
	
		
	}

	@Test (groups = {"smoke"})
	public void test2()
	{

			System.out.println("------------------------test 2");


	}
	
	@Test (groups = {"smoke","sanity"})
	public void test3()
	{

			System.out.println("---------------------test3");

	}
	
	@Test (groups = {"regression"})
	public void test4()
	{

			System.out.println("---------------------test4");

	}
	
	@Test (groups = {"sanity","regression"})
	public void test5()
	{

			System.out.println("---------------------test3");

	}
	
	
	@AfterMethod
	public void  aftermethod()
	{
		System.out.println("just report");
	}
	@AfterClass
	public void Afterclass()
	{
		System.out.println("end");
	}

}
