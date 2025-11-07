Feature: Test OHRM CRM

  @LoginPage @SachinG @Regression
  Scenario: Test Login Functionality
    Given user open a Ohrm url
    When user enter valid username and password
    Then user click on login button

@PIM_Page @ShiwaniS @Regression    
    Scenario: Test PIM page
    Given  User click on PIM button
    Then User click on Add_Emp button
    And User enter "Shiwani" as firstName and "Vinayak" as MidName and "Sonawane" as lastName
    And Click on Save button