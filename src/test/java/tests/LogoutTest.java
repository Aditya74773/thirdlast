package tests;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LogoutTest {

    @Test
    public void logoutTest() throws Exception {

        WebDriver driver = new ChromeDriver();

        driver.get("C:\\Users\\Aditya kumar\\IdeaProjects\\thirdlast\\logout.html");

        driver.findElement(By.id("logoutBtn"))
                .click();

        String msg =
                driver.findElement(By.id("msg"))
                        .getText();

        Assert.assertEquals(msg,
                "Logout Successful");

        System.out.println("Logout Test Passed");

        Thread.sleep(3000);

        driver.quit();
    }
}