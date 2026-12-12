Feature: SauceDemo shopping application
 Background:
  Given user opens the SauceDemo application

 Scenario Outline: Validate login with valid and invalid credentials
  When user enters username "<username>"
  And user enters password "<password>"
  And user clicks on login button
  Then login result should be "<result>"
  Examples:
   | username        | password     | result  |
   | standard_user   | secret_sauce | success |
   | invalid_user    | wrong_pass   | failure |
   | locked_out_user | secret_sauce | failure |

 Scenario: Add product to cart
  Given user logs in with valid credentials
  When user adds a product to the cart
  Then product should be displayed in the cart

 Scenario: Complete checkout
  Given user logs in with valid credentials
  And user adds a product to the cart
  When user proceeds to checkout
  And user enters checkout information
  And user completes the order
  Then order confirmation should be displayed