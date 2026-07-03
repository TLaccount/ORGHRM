Feature: Login with OrangeHrm

@Smoke
  Scenario: verify OrangeHrm Welcome page
   
    Given navigate the app url
    When enter the username 
    When enter the password 
    When click on login
    Then verify welcomePage
    When click on logout