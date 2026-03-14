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

public class ValidLoginTest {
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
            System.err.println("Exception during ValidLoginTest setup: " + e.getMessage());
            throw e;
        }
    }

    @Test
    public void testValidSalesforceLogin() {
        try {
            driver.get("https://login.salesforce.com/?locale=in");
            loginPage = new LoginPage(driver);

            loginPage.enterUsername("valid.user@salesforce.com");
            loginPage.enterPassword("ValidPassword123");
            loginPage.clickLogin();

            boolean isDashboardLoaded = loginPage.isDashboardDisplayed();
            Assert.assertTrue(isDashboardLoaded, "Dashboard should be visible after valid login");

        } catch (Exception e) {
            System.err.println("Exception during testValidSalesforceLogin execution: " + e.getMessage());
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
            System.err.println("Exception during ValidLoginTest teardown: " + e.getMessage());
        }
    }
}
