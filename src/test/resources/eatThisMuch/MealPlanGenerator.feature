Feature: Verify the right meal plan is generated


  @verifyCalories
  Scenario Outline: Verify calories in meal plan
    Given user goes to url "https://www.eatthismuch.com/"
    When user enters <calories> calories
    And user selects <numberOfMeals> meals
    And user clicks on generate button
    Then verify calories amount in meal plan
    Examples:
      | calories | numberOfMeals |
      | 2500     | 4             |
      | 1800     | 3             |
      | 3000     | 5             |
      | 5000     | 6             |
      | 10000    | 6             |
      | 100      | 1             |

  @verifyMeals
  Scenario: Verify calories in meal plan
    Given user goes to url "https://www.eatthismuch.com/"
    When user enters 2500 calories
    And user selects meals
      | 1 |
      | 2 |
      | 4 |
      | 6 |
#    And user clicks on generate button
    Then verify calories amount in meal plan



