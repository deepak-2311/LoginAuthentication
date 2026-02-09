Feature: Login

Scenario: Valid Login
Given user opens browser
When user enters valid username and password
Then user should login successfully

Scenario: Invalid Login
Given user opens browser
When user enters invalid username and password
Then error message should display

Scenario: Empty Username
Given user opens browser
When user leaves username empty
Then validation message should display

Scenario: Empty Password
Given user opens browser
When user leaves password empty
Then validation message should display

Scenario: Logout
Given user logged in
When user clicks logout
Then user should logout successfully
