@tag
Feature: Purchase product from e-commerce website

  Background:
    Given Navigate to the landing page
@Regression
  Scenario Outline:
     Positive case to purchase the order
     
    Given Login with username <username> and password <password>
    When add the product<productName> to the card
    And  Checkout the product<productName> from the cart
    Then "THANKYOU FOR THE ORDER." message is displayed on the confirmation page.
    
    Examples:
|username               |password |productName|
|rajavelu20592@gmail.com|Raja@1992|ZARA COAT 3|
     
     
