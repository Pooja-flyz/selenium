package testng;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class CopyPaste {

    WebDriver driver;

    @BeforeClass
    public void setUp() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://register.rediff.com/register/register.php?FormName=user_details");
    }

    @Test
    public void test() {

        // Locate Full Name field
        WebElement fullname = driver.findElement(
                By.xpath("//input[contains(@name,'name')]"));

        // Locate Rediffmail ID field
        WebElement rediffmailid = driver.findElement(
                By.xpath("//*[contains(@name,'login')]"));

        // Enter text in Full Name
        fullname.sendKeys("abc");

        // Create Actions object
        Actions act = new Actions(driver);

        // Select all (Ctrl + A)
        act.keyDown(fullname, Keys.CONTROL)
           .sendKeys("a")
           .keyUp(Keys.CONTROL)

        // Copy (Ctrl + C)
           .keyDown(fullname, Keys.CONTROL)
           .sendKeys("c")
           .keyUp(Keys.CONTROL)

        // Paste (Ctrl + V)
           .keyDown(rediffmailid, Keys.CONTROL)
           .sendKeys("v")
           .keyUp(Keys.CONTROL)

           .perform();
    }
}