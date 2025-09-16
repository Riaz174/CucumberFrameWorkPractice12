Feature: Contact Function of the application

  @Adhoc
  Scenario Outline: 
    Verify that when user clicks the Contact button, join us form displays and after putting the valid credentials, when the user clicks the register button, Cofirmation message is displayed.

    Given I navigate to protrainingtech.com
    When User clicks the contact button
    Then User see that Join Us form displayed
    When User enters the value of "<FirstName>"
    And User put in the value of "<LastName>"
    And User enter the value of "<email>"
    And User writes the "<phone>"
    When user click the register button
    Then User able to see cofirmation message displayed.

    Examples: 
      | FirstName | LastName | email            | phone      |
      | Saleem    | Shahbaz  | saleem@gmail.com | 3565156233 |
