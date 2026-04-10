package com.qa.eatThisMuch.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.BrowserUtils;

public class HomePage {

    public HomePage(WebDriver driver) {
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "input[type=number]")
    public WebElement caloriesInput;

    @FindBy(tagName = "select")
    public WebElement mealsNumberDropdown;


    @FindBy(css = "button[type=submit]")
    public WebElement generateButton;


    @FindBy(xpath = "//h3[.='Your Meal Plan']/../div/div")
    public WebElement totalCalories;



    public void selectNumberOfMeals(int number) {
        BrowserUtils.selectBy(mealsNumberDropdown, Integer.toString(number), "text");
    }

}
