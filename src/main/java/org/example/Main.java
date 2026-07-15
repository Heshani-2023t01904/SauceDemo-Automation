package org.example;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Main {

    // මෙතැන 'main' ක්‍රමය වෙනුවට @Test යොදා ඇත.
    @Test
    public void loginTest() throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        try {
            driver.get("https://www.saucedemo.com/");
            driver.findElement(By.id("user-name")).sendKeys("standard_user");
            driver.findElement(By.id("password")).sendKeys("secret_sauce");
            driver.findElement(By.id("login-button")).click();

            String expectedUrl = "https://www.saucedemo.com/inventory.html";
            String actualUrl = driver.getCurrentUrl();

            // TestNG වලදී Pass/Fail තීරණය කරන්නේ 'if-else' වලින් නොව මේ Assertions හරහායි
            Assert.assertEquals(actualUrl, expectedUrl, "Login වීම අසාර්ථකයි!");

            Thread.sleep(5000); // බලාගැනීමට තත්පර 5ක් ලබා දීම

        } finally {
            driver.quit();
        }
    }
}