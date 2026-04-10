package com.qa.sauceDemo.stepDefinitions;

import com.qa.sauceDemo.pages.CartPage;
import com.qa.sauceDemo.pages.CheckoutPage;
import com.qa.sauceDemo.pages.InventoryPage;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.BrowserUtils;

import java.time.Duration;

import static utils.Driver.driver;

public class CheckoutSteps {
    InventoryPage inventoryPage = new InventoryPage(driver);
    CheckoutPage checkoutPage = new CheckoutPage(driver);
    CartPage cartPage = new CartPage(driver);
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));


    @Then("add product to cart")
    public void add_product_to_cart() throws InterruptedException {
        Thread.sleep(1000);
        inventoryPage.addToCartSLBackpack.click();
    }

    @Then("user adds {string} to cart")
    public void user_adds_to_cart(String productName) throws InterruptedException {
        Thread.sleep(1000);
        String productXpath = "//div[.='" + productName + "']/ancestor::div[@class='inventory_item_description']//button";
        driver.findElement(By.xpath(productXpath)).click();
    }


    @Then("user goes to cart")
    public void user_goes_to_cart() {
        wait.until(ExpectedConditions.elementToBeClickable(inventoryPage.cart));
        BrowserUtils.clickJS(driver, inventoryPage.cart);

    }

    @Then("user clicks on checkout")
    public void user_clicks_on_checkout() {
        cartPage.checkoutButton.click();
    }

    @Then("user provides firstname {string} lastname {string} and zipcode {string} and clicks continue")
    public void user_provides_firstname_lastname_and_zipcode_and_clicks_continue(String firstname, String lastname, String zipcode) throws InterruptedException {
        checkoutPage.enterDetailsAndContinue(firstname, lastname, zipcode);
    }

    @Then("user click on finish")
    public void user_click_on_finish() throws InterruptedException {
        Thread.sleep(2000);
        checkoutPage.clickFinishButton();

    }

    @Then("verify the order was placed")
    public void verify_the_order_was_placed() {
        String expectedHeader = "Thank you for your order!";
        wait.until(ExpectedConditions.visibilityOf(checkoutPage.header));
        String actualHeader = checkoutPage.header.getText();
        Assert.assertTrue(checkoutPage.header.isDisplayed());
        Assert.assertEquals(expectedHeader, actualHeader);
    }

}
