# language: en
Feature: SauceDemo E2E Purchase Flow
  As a registered user
  I want to complete a full purchase on SauceDemo
  So that I can validate the end-to-end checkout process

  Background:
    Given the user is on the SauceDemo login page

  @smoke @e2e
  Scenario: Complete purchase flow with two products
    When the user logs in with username "standard_user" and password "secret_sauce"
    And the user adds 2 products to the cart
    And the user views the cart
    And the user completes the purchase form with first name "Jhoana", last name "Rojas" and postal code "12345"
    And the user finalizes the order
    Then the confirmation message "THANK YOU FOR YOUR ORDER" should be displayed
