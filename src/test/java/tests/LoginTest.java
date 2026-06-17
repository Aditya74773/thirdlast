package tests;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class LoginTest {

    @Test
    public void loginTest() throws Exception {

        WebDriver driver = new ChromeDriver();

        driver.get("C:\\Users\\Aditya kumar\\IdeaProjects\\thirdlast\\login.html");

        driver.findElement(By.id("username"))
                .sendKeys("admin");

        driver.findElement(By.id("password"))
                .sendKeys("123");

        driver.findElement(By.id("loginBtn"))
                .click();

        String msg =
                driver.findElement(By.id("msg"))
                        .getText();

        Assert.assertEquals(msg,
                "Login Successful");

        System.out.println("Login Test Passed");

        Thread.sleep(3000);

        driver.quit();
    }
}