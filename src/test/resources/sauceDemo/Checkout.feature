Feature: checkout products

  Background:
    Given user is on "https://www.saucedemo.com/"


  @checkout
  Scenario: Verify happy path
    When user enters username "standard_user"
    And user enters password "secret_sauce"
    And user clicks on login button
    Then verify user is logged in
    And add product to cart
    And user goes to cart
    And user clicks on checkout
    And user provides firstname "John" lastname "Doe" and zipcode "89023" and clicks continue
    And user click on finish
    Then verify the order was placed


      #5 sets of data

  @checkouts
#    HOMEWORK
  Scenario Outline: Verify different users happy path
    When user enters username "<username>"
    And user enters password "<password>"
    And user clicks on login button
    Then verify user is logged in
    And user adds "<productName>" to cart
    And user goes to cart
    And user clicks on checkout
    And user provides firstname "<name>" lastname "<surname>" and zipcode "<zipcode>" and clicks continue
    And user click on finish
    Then verify the order was placed
    Examples:
#    5 sets of data
      | username      | password     | productName                       | name   | surname  | zipcode |
      | standard_user | secret_sauce | Sauce Labs Backpack               | Rose   | Dawson   | 60600   |
      | standard_user | secret_sauce | Sauce Labs Bike Light             | John   | Doe      | 60603   |
      | standard_user | secret_sauce | Sauce Labs Bolt T-Shirt           | Ariana | Grande   | 60602   |
      | visual_user   | secret_sauce | Sauce Labs Fleece Jacket          | Agatha | Christie | 60601   |
      | visual_user   | secret_sauce | Sauce Labs Onesie                 | Agatha | Christie | 60601   |
      | visual_user   | secret_sauce | Test.allTheThings() T-Shirt (Red) | Agatha | Christie | 60601   |