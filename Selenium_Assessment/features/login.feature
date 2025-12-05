@login
Feature: Login functionality
Scenario: Valid login with correct credentials
Given user is on the login page
When the user enters Username "Admin" and Password "admin123"
Then users logged in


