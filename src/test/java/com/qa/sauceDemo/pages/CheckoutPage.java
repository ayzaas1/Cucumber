package com.qa.sauceDemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.BrowserUtils;

import java.time.Duration;

import static utils.Driver.driver;

public class CheckoutPage {
    public CheckoutPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    @FindBy(id = "first-name")
    public WebElement firstName;

    @FindBy(id = "last-name")
    public WebElement lastName;


    @FindBy(id = "postal-code")
    public WebElement zipCode;

    @FindBy(id = "continue")
    public WebElement continueButton;

    @FindBy(xpath = "//button[.='Finish']")
    public WebElement finishButton;


    @FindBy(xpath = "//h2")
    public WebElement header;

    public void enterDetailsAndContinue(String firstname, String lastname, String zipcode) {
        this.firstName.sendKeys(firstname);
        this.lastName.sendKeys(lastname);
        this.zipCode.sendKeys(zipcode);
        continueButton.click();
    }

    public void clickFinishButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//button[.='Finish']")));
        wait.until(ExpectedConditions.elementToBeClickable(finishButton));
        BrowserUtils.clickJS(driver, finishButton);
    }


}
