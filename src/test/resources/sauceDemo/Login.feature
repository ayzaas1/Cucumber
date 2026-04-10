@loginTests @regression

Feature: Verify login functionality


  Background:
    Given user is on "https://www.saucedemo.com/"

#this 1 runs only 1 time, but for many use scario outline
# so this scenario is redundant
  @loginHappyPath
  Scenario: Verify happy path, valid login
    When user enters username "standard_user"
    And user enters password "secret_sauce"
    And user clicks on login button
    Then verify user is logged in


  @lockedOutUserLogin
  Scenario: Verify locked out user
    When user enters username "locked_out_user"
    And user enters password "secret_sauce"
    And user clicks on login button
    Then verify user has been locked out error message


  @login2
  Scenario Outline: Verify different type of users
    When user enters username "<username>"
    And user enters password "<password>"
    And user clicks on login button
    Then verify user is logged in
    Examples:
      | username      | password     |
      | standard_user | secret_sauce |
      | problem_user  | secret_sauce |
      | visual_user   | secret_sauce |
      | error_user    | secret_sauce |