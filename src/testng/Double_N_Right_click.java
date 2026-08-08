//Open Chrome browser.
//Open Guru99 context menu page.
//Right-click on the button.
//Click Edit from the context menu.
//Read the alert text.
//Accept the alert.
//Double-click the button.
//Accept the second alert.

package testng;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Double_N_Right_click {

    WebDriver driver;

    @BeforeClass
    public void setUp() {

        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://demo.guru99.com/test/simple_context_menu.html");
    }

    @Test
    public void test() {

        // Create Actions object
        Actions act = new Actions(driver);

        // Locate Right Click button
        WebElement rightClickButton = driver.findElement(
                By.xpath("//*[@id='authentication']/span"));

        // Perform Right Click
        act.contextClick(rightClickButton).perform();

        // Click Edit option
        driver.findElement(
                By.xpath("//*[@id='authentication']/ul/li[1]/span")).click();

        // Handle first alert
        Alert alert = driver.switchTo().alert();
        System.out.println("First Alert: " + alert.getText());
        alert.accept();

        // Locate Double Click button
        WebElement doubleClickButton = driver.findElement(
                By.xpath("//*[@id='authentication']/button"));

        // Perform Double Click
        act.doubleClick(doubleClickButton).perform();

        // Handle second alert
        Alert alert2 = driver.switchTo().alert();
        System.out.println("Second Alert: " + alert2.getText());
        alert2.accept();
    }
}
