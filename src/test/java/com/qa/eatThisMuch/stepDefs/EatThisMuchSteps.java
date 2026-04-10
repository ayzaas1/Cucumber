package com.qa.eatThisMuch.stepDefs;

import com.qa.eatThisMuch.pages.HomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import utils.BrowserUtils;
import utils.Driver;

import java.util.List;

public class EatThisMuchSteps {

    WebDriver driver = Driver.getDriver("chrome");
    HomePage homePage = new HomePage(driver);
    int calories;


    @Given("user goes to url {string}")
    public void user_goes_to_url(String url) {
        driver.get(url);
    }

    @When("user enters {int} calories")
    public void user_enters_calories(Integer calories) {
        homePage.caloriesInput.clear();
        homePage.caloriesInput.sendKeys(calories.toString());
        this.calories = calories;
    }

    @When("user selects {int} meals")
    public void user_selects_meals(Integer mealsNumber) throws InterruptedException {
        Thread.sleep(1000);
        homePage.selectNumberOfMeals(mealsNumber);

    }

    @When("user clicks on generate button")
    public void user_clicks_on_generate_button() {
        BrowserUtils.clickJS(driver, homePage.generateButton);

    }

    @Then("verify calories amount in meal plan")
    public void verify_calories_amount_in_meal_plan() {
        System.out.println(homePage.totalCalories.getText());
        String totalCalories = homePage.totalCalories.getText().trim();
//        totalCalories = totalCalories.substring(0, totalCalories.indexOf(" ")); // the other way to split using substring
        totalCalories = totalCalories.split(" ")[0];
        int actualCalories = Integer.parseInt(totalCalories);
        int expectedCalories = this.calories;

        //verify actualCalories is +- 100 calories from expectedCalories

        Assert.assertTrue(actualCalories >= (expectedCalories - 100) && actualCalories <= (expectedCalories + 100));
    }


    @When("user selects meals")
    public void user_selects_meals(io.cucumber.datatable.DataTable dataTable) throws InterruptedException {
        List<String> mealsNumList = dataTable.asList();
        for (String mealNum : mealsNumList) {
            Thread.sleep(2000);
            homePage.selectNumberOfMeals(Integer.parseInt(mealNum));
//            homePage.generateButton.click();
        }
    }


}
