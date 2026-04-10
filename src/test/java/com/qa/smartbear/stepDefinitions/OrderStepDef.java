package com.qa.smartbear.stepDefinitions;

import com.qa.smartbear.pages.SmartLoginPage;
import com.qa.smartbear.pages.SmartMainPage;
import com.qa.smartbear.pages.SmartOrderPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import utils.ConfigReader;
import utils.Driver;

import static utils.Driver.driver;

public class OrderStepDef {

    WebDriver driver = Driver.getDriver("chrome");
    SmartLoginPage smartLoginPage = new SmartLoginPage(driver);
    SmartMainPage smartMainPage = new SmartMainPage(driver);
    SmartOrderPage smartOrderPage = new SmartOrderPage(driver);

    @Given("User provides username, password and click login button")
    public void user_provides_username_password_and_click_login_button() {

        smartLoginPage.login(ConfigReader.readProperty("smart_username"), ConfigReader.readProperty("smart_password"));
    }

    @When("User clicks the orderLink from MainPage")
    public void user_clicks_the_order_link_from_main_page() throws InterruptedException {
        Thread.sleep(2000);
        smartMainPage.clickOrderButton();
    }

    @When("User provides {string},{string} for Product Information")
    public void user_provides_for_product_information(String productName, String quantity) {
        smartOrderPage.provideProductInformation(productName, quantity);
    }

    @When("User provides {string},{string},{string},{string},{string} for Address Information")
    public void user_provides_for_address_information(String customerName, String street, String city, String state, String zipCode) {
        smartOrderPage.provideAddressInformation(customerName, street, city, state, zipCode);
    }

    @When("User provides {string}, {string},{string} for Payment Information")
    public void user_provides_for_payment_information(String cardType, String cardNumber, String expireDate) {
        smartOrderPage.providePaymentInformation(cardType, cardNumber, expireDate);
    }

    @Then("User clicks process button and validate {string}")
    public void user_clicks_process_button_and_validate(String expectedMessage) {
        smartOrderPage.clickProcessButtonAndValidateMessage(expectedMessage);
    }

}
