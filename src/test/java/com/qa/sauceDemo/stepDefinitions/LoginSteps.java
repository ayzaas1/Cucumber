package com.qa.sauceDemo.stepDefinitions;

import com.qa.sauceDemo.pages.LoginPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.BrowserUtils;
import utils.Driver;

import java.time.Duration;

public class LoginSteps {
    WebDriver driver = Driver.getDriver("chrome");
    LoginPage loginPage = new LoginPage(driver);

    @Given("user is on {string}")
    public void user_is_on(String url) {
        driver.get(url);
    }

    @When("user enters username {string}")
    public void user_enters_username(String username) throws InterruptedException {
        loginPage.username.sendKeys(username);
    }

    @When("user enters password {string}")
    public void user_enters_password(String password) throws InterruptedException {
        loginPage.password.sendKeys(password);
        BrowserUtils.sendKeysJS(driver, loginPage.password, password);
    }

    @When("user clicks on login button")
    public void user_clicks_on_login_button() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(loginPage.loginBtn));
        BrowserUtils.clickJS(driver, loginPage.loginBtn);
    }

    @Then("verify user is logged in")
    public void verify_user_is_logged_in() throws InterruptedException {
        Thread.sleep(1000);
        String expectedUrl = "https://www.saucedemo.com/inventory.html";
        String actualUrl = driver.getCurrentUrl();
        Assert.assertEquals(expectedUrl, actualUrl);
    }

    @Then("verify user has been locked out error message")
    public void verify_user_has_been_locked_out_error_message() {
        String expectedErrorMessage = "Epic sadface: Sorry, this user has been locked out.";
        String actualMessage = loginPage.lockedOutMessage.getText();
        Assert.assertEquals(expectedErrorMessage, actualMessage);

    }

}
