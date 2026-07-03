Feature:login with orangehrm

Background:
Given open the firefox browser
And navigate the app url
When enter the username

Scenario:verify login with orangehrm
And enter the invalid password
When login failed
But user should see error messege



Scenario: Verify user login
And enter the password
When click on login
Then verify welcomePage

