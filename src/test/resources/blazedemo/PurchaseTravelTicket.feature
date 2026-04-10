  @regression

  #hashtag is a comment in feature file
  #Feature is a general description of what you are testing
Feature: Validating Find flights functionality (pizza)
#Scenario means test case

#Background is the keyword that runs before each scenario
  Background: Navigation, departure, and destination
#    Given User navigates to the 'https://www.blazedemo.com/'
    When User chooses 'Boston' for departure
    And User chooses 'London' for destination and click find-flights button


  Scenario: Happy Path Flight Functionality (slice of pizza)
      #given is a keyword for precondition
    #when is a keyword for Actions
#    When User chooses 'Boston' for departure
    #And continues action
#    And User chooses 'London' for destination and click find-flights button
    #Then is about a result of action, used for validation
    Then User validates 'Flights from Boston to London:' header from the next page

  #1st STEP IS WRITING YOUR TEST CASE
  #2nd RUN AND GET your SNIPS(READY METHODS)
  #3d COPY THE SNIP AND PUT THEN UNDER STEP DEFINITION CLASS

#Navigate the website
#Choose Boston for departure and London for destination and click button
#YOu can split the information boxes from name to zipcode and card to rest
#check remember me button is visible enable and not selected then click and click purchaseflight button
#Validate the message Thank you for your purchase today!
@smoke
  Scenario: Validate purchase ticket functionality
#    Given User navigates to the 'https://www.blazedemo.com/'
#    When User chooses 'Boston' for departure
#    And User chooses 'London' for destination and click find-flights button
    And User chooses the first flight
    And User provides 'Ahmet','2054 wall','Des Plaines','IL','603434' to information section
    And User provides 'American Express','435534543543554','10','2026','Ahmet Baldir' to card Information section
    And User clicks remember me Button and purchase flight button
    Then User validates 'Thank you for your purchase today!' from next page
