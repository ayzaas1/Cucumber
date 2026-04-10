@regression
Feature: verify user can select departure and destination

#  Background:
#  Given User navigates to the 'https://www.blazedemo.com/'


  Scenario Outline: Happy Path Flight Functionality for different sets of data
    When User chooses "<departure>" for departure
    And User chooses "<destination>" for destination and click find-flights button
    Then User validates "<header>" header from the next page
    Examples:
      | departure | destination | header                              |
      | Boston    | London      | Flights from Boston to London:      |
      | Paris     | Rome        | Flights from Paris to Rome:         |
      | San Diego | New York    | Flights from San Diego to New York: |
      | Portland  | Berlin      | Flights from Portland to Berlin:    |

