package testng;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Drag_N_Drop {

    WebDriver driver;

    @BeforeClass
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.globalsqa.com/demo-site/draganddrop/");
    }

    @Test
    public void test() throws Exception {
    	
    	Thread.sleep(2000);

        // Switch to the iframe that contains the drag-and-drop elements
        driver.switchTo().frame(driver.findElement(By.cssSelector(".demo-frame")));

        WebElement source = driver.findElement(By.xpath("//*[@id='gallery']/li[1]/img"));
     
        WebElement dest = driver.findElement(By.xpath("//*[@id='trash']"));
    
    Actions act = new Actions(driver);
    	
    act.dragAndDrop(source, dest).perform();
    
    
    
    
    }
}
