Feature: Login Functionality for TutorialsNinja Website

  As a user of the TutorialsNinja website
  He should be able to log to the account
  So that he can view the website 

  Background:
    Given user is on the TutorialsNinja login page

  Scenario: To verify Successful login with valid credentials
    When user entered a valid username
    And user entered a valid password
    And user clicked on the login button
    Then user should be logged in successfully