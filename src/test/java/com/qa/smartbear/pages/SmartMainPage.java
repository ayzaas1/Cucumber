package com.qa.smartbear.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SmartMainPage {


    public SmartMainPage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }


    @FindBy(linkText = "Order")
    WebElement orderButton;

    public void clickOrderButton() {
        orderButton.click();
    }


}
