package com.salesforce.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(xpath = "//input[@type='email']")
    private WebElement usernameInput;

    @FindBy(xpath = "//input[@type='password']")
    private WebElement passwordInput;

    @FindBy(xpath = "//input[@type='submit']")
    private WebElement loginButton;

    @FindBy(xpath = "//div[@id='error']")
    private WebElement loginErrorMessage;

    // Salesforce Lightning dashboard elements or classic app launcher
    @FindBy(xpath = "//div[contains(@class, 'appLauncher')] | //div[contains(@id, 'AllTab_Tab')] | //span[text()='Home']")
    private WebElement dashboardSuccessElement;

    public LoginPage(WebDriver driver) {
        try {
            this.driver = driver;
            this.wait = new WebDriverWait(this.driver, Duration.ofSeconds(15));
            PageFactory.initElements(this.driver, this);
        } catch (Exception e) {
            System.err.println("Exception initializing LoginPage: " + e.getMessage());
        }
    }

    public void enterUsername(String username) {
        try {
            WebElement userField = wait.until(ExpectedConditions.visibilityOf(usernameInput));
            userField.clear();
            userField.sendKeys(username);
        } catch (Exception e) {
            System.err.println("Exception while entering username: " + e.getMessage());
            throw e;
        }
    }

    public void enterPassword(String password) {
        try {
            WebElement passField = wait.until(ExpectedConditions.visibilityOf(passwordInput));
            passField.clear();
            passField.sendKeys(password);
        } catch (Exception e) {
            System.err.println("Exception while entering password: " + e.getMessage());
            throw e;
        }
    }

    public void clickLogin() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
        } catch (Exception e) {
            System.err.println("Exception while clicking login button: " + e.getMessage());
            throw e;
        }
    }

    public boolean isErrorMessageDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOf(loginErrorMessage)).isDisplayed();
        } catch (org.openqa.selenium.StaleElementReferenceException e) {
            // If DOM reloads the error dynamically, attempt to grab it again.
            System.err.println("StaleElement encountered, retrying error message check...");
            return wait.until(ExpectedConditions.visibilityOf(loginErrorMessage)).isDisplayed();
        } catch (Exception e) {
            System.err.println("Exception while checking error message: " + e.getMessage());
            return false;
        }
    }

    public boolean isDashboardDisplayed() {
        try {
            // After valid login, Salesforce redirects the user away from the initial login URL.
            // Since destination URLs can vary wildly (my.salesforce.com, lightning.force.com, etc.),
            // the safest check is waiting for the URL to change from the base login URL.
            return wait.until(ExpectedConditions.not(ExpectedConditions.urlContains("login.salesforce.com")));
        } catch (Exception e) {
            System.err.println("Exception while checking dashboard URL change: " + e.getMessage());
            return false;
        }
    }
}
