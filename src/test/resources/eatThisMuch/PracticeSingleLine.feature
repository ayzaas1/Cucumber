Feature: This is to practice single line data sets


  @googleHistory
  Scenario: verify google search happy path
    Given user goes to google search
    When user enters logs in to google account
    Then verify user can search and see below results
      | apple               |
      | wooden spoon        |
      | weather in New York |
      | vegetarian foods    |
    And user logs out
    Then verify user history is not saved


  @googleHistory2
  Scenario: verify google search happy path
    Given user goes to google search
    When user enters logs in to google account
    Then verify if user searches for product the user should get the result
      | product          | result  |
      | 2 + 2            | 4       |
      | 100 cm in meters | 1 meter |
      | 78 F C           | 35 C    |
    And user logs out
    Then verify user history is not saved


  @googleHistory3
  Scenario: verify google search happy path
    Given user goes to google search
    When user enters logs in to google account
    Then verify if user searches for product
      | product          | result  | hello | why  |      | same  | rome  |
      | 2 + 2            | 4       | bye   | I    | now  | some  | rhyme |
      | 100 cm in meters | 1 meter | no    | can  | wow  | com   | fame  |
      | 78 F C           | 35 C    | yes   | want | boom | blame | lame  |
    And user logs out
    Then verify user history is not saved