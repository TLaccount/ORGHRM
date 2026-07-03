Feature: Login with OrangeHrm

@Smoke
  Scenario: verify OrangeHrm Welcome page
   
    Given navigate the app url
    When enter the username 
    When enter the password 
    When click on login
    Then verify welcomePage
    When click on logout
    
@Regression
    Scenario Outline:Retest on login orangehrm
    Given navigate the app url
    When enter the username "<username>"
    When enter the password "<password>"
    When click on login
    Then verify welcomePage
    When click on logout
    
    Examples:
    |username||password|
    |admin||admin123|
    |admin||password|
    |username||admin123|
    |username||password|
    