package com.salesforce.tests;

import com.salesforce.pages.LoginPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class InvalidLoginTest {
    private WebDriver driver;
    private LoginPage loginPage;

    @BeforeTest
    public void setup() {
        try {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();
            options.addArguments("--remote-allow-origins=*");
            driver = new ChromeDriver(options);
            driver.manage().window().maximize();
        } catch (Exception e) {
            System.err.println("Exception during InvalidLoginTest setup: " + e.getMessage());
            throw e;
        }
    }

    @Test
    public void testInvalidSalesforceLogin() {
        try {
            driver.get("https://login.salesforce.com/?locale=in");
            loginPage = new LoginPage(driver);

            loginPage.enterUsername("invalid.user@salesforce.com");
            loginPage.enterPassword("WrongPassword123");
            loginPage.clickLogin();

            boolean isErrorVisible = loginPage.isErrorMessageDisplayed();
            Assert.assertTrue(isErrorVisible, "Error message should be visible after invalid login");

        } catch (Exception e) {
            System.err.println("Exception during testInvalidSalesforceLogin execution: " + e.getMessage());
            Assert.fail("Test failed due to exception: " + e.getMessage());
        }
    }

    @AfterTest
    public void teardown() {
        try {
            if (driver != null) {
                driver.quit();
            }
        } catch (Exception e) {
            System.err.println("Exception during InvalidLoginTest teardown: " + e.getMessage());
        }
    }
}
