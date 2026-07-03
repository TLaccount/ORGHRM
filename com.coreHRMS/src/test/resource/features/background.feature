Feature:login with orangehrm
Background:
Given open the firefox browser
Given navigate the app url

Scenario: Verify user login
When enter valid username and password
Then verified login successful

Scenario: Verify user Regession
When enter invalid username and password
Then verified login failure
