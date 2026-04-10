@regression
Feature: Testing the Order functionality of the SmartBear

  Scenario Outline: Happy Path Order Functionality
    Given User provides username, password and click login button
    When User clicks the orderLink from MainPage
    And User provides '<product>','<quantity>' for Product Information
    And User provides '<CustomerName>','<Street>','<City>','<State>','<ZipCode>' for Address Information
    And User provides '<CardType>', '<CardNumber>','<ExpireDate>' for Payment Information
    Then User clicks process button and validate '<Message>'


    Examples:
      | product     | quantity | CustomerName | Street       | City       | State | ZipCode | CardType         | CardNumber   | ExpireDate | Message                                |
      | MyMoney     | 4        | Ahmet        | 20542 Avenue | DesPlaines | IL    | 603434  | Visa             | 123456789123 | 06/26      | New order has been successfully added. |
      | FamilyAlbum | 4        | Ahmet        | 20542 Avenue | DesPlaines | IL    | 603434  | Mastercard       | 123456789123 | 06/26      | New order has been successfully added. |
      | ScreenSaver | 4        | Ahmet        | 20542 Avenue | DesPlaines | IL    | 603434  | American Express | 123456789123 | 06/26      | New order has been successfully added. |