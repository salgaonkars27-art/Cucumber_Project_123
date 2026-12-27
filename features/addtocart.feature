Feature: End-to-End Add to Cart Functionality for TutorialsNinja Website

  As a user of the TutorialsNinja website

  He should be able to login, search for products and add products to the shopping cart

  So that he can purchase the selected products

  Background:

    Given user is on the TutorialsNinja login page

  Scenario: To verify Successful addition of product to the shopping cart after login

    When user enters a valid username

    And user enters a valid password

    And user clicks on the Login button

    Then user should be successfully logged in

    When user enters a valid product name in the search box

    And user clicks on the search button

    Then user should get relevant search results

    When user selects the required product

    And user clicks on the Add to Cart button

    Then the product should be successfully added to the shopping cart

    And user should see a success message confirming the product is added to the cart

    When user navigates to the shopping cart

    Then the selected product should be displayed in the shopping cart