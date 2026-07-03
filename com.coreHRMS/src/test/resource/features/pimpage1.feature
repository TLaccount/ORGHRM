Feature: Login with OrangeHrm

  Scenario: verify OrangeHrm Welcome page
    Given open the browser
    Given navigate the app url
    When enter the username 
    |username|
    |admin|
    When enter the password 
    |password|
    |admin123|
    When click on login
    Then verify welcomePage
    When click on logout
