package testng;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class DragAndDrop2 {

	  WebDriver driver;

	    @BeforeClass
	    public void setUp() {
	        driver = new ChromeDriver();
	        driver.manage().window().maximize();
	        driver.get("https://demo.guru99.com/test/drag_drop");
	    }
	    
	    @Test
	    public void drag_N_drop() throws Exception
	    {
	    	Thread.sleep(2000);

	    	WebElement source1 = driver.findElement(By.xpath("//*[@id=\"fourth\"]/a"));
	    	WebElement destination1 = driver.findElement(By.xpath("//*[@id=\"amt7\"]/li"));
	    	
	    	WebElement source2 = driver.findElement(By.xpath("//*[@id=\"credit2\"]/a"));
	    	WebElement destination2 = driver.findElement(By.xpath("//*[@id=\"bank\"]/li"));
	    	

	    	WebElement source3 = driver.findElement(By.xpath("//*[@id=\"credit1\"]/a"));
	    	WebElement destination3 = driver.findElement(By.xpath("//*[@id=\"loan\"]/li"));
	    	
	    	WebElement source4 = driver.findElement(By.xpath("//*[@id=\"credit2\"]/a"));
	    	WebElement destination4 = driver.findElement(By.xpath("//*[@id=\"amt8\"]/li"));
	    	
	    	
	    	Actions act = new Actions(driver);
	    	act.dragAndDrop(source1, destination1).perform();
    	
	    	act.dragAndDrop(source2, destination2).perform();
	    	act.dragAndDrop(source3, destination3).perform();
	    	
	    	act.dragAndDrop(source4, destination4).perform();
	    }
	
}
