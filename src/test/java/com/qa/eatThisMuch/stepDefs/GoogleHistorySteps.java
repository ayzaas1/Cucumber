package com.qa.eatThisMuch.stepDefs;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;
import java.util.Map;

public class GoogleHistorySteps {

    @Given("user goes to google search")
    public void user_goes_to_google_search() {
        System.out.println("user is on google search page:");
    }

    @When("user enters logs in to google account")
    public void user_enters_logs_in_to_google_account() {
        System.out.println("user logged in to google account");
    }

    @Then("verify user can search and see below results")
    public void verify_user_can_search_and_see_below_results(io.cucumber.datatable.DataTable dataTable) {
        List<String> searchKeywords = dataTable.asList();
        for (String keyword : searchKeywords) {
            System.out.println("user searched for: " + keyword);
            System.out.println("user got results for: " + keyword);
        }
    }

    @Then("user logs out")
    public void user_logs_out() {
        System.out.println("user logged out");
    }

    @Then("verify user history is not saved")
    public void verify_user_history_is_not_saved() {
        System.out.println("user history was not saved");
    }

    @Then("verify if user searches for product the user should get the result")
    public void verify_if_user_searches_for_product_the_user_should_get_the_result(io.cucumber.datatable.DataTable dataTable) {
        Map<String, String> dataMap = dataTable.asMap();
        System.out.println(dataMap);
//{product = result, 2 + 2 =4 etc }

        for (String key : dataMap.keySet()) {
            System.out.println("Key: " + key);
            System.out.println("Value: " + dataMap.get(key));
        }
    }

    @Then("verify if user searches for product")
    public void verify_if_user_searches_for_product(io.cucumber.datatable.DataTable dataTable) {
        List<List<String>> data = dataTable.asLists();
        for (List<String> row : data) {
            for (String cell : row) {
                System.out.println(cell);
            }
            System.out.println();
        }
    }
}


