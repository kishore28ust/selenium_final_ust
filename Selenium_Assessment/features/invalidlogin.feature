@test2
Feature: Login functionality
Scenario: login with invalid credentials
Given user in login page
When the user enters invalid Username "AdminTest" and Password "admin"
Then system displays invalid credentials