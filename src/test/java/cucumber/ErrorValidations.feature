@tag
Feature: Error validation
	I want to use this template for my feature file

	@ErrorValidation
    Scenario Outline: Negative Test of Login Page
  
    Given I landed on Ecommerce Page
    When Logged in with username <name> and password <password>
    Then "Sorry, this user has been locked out." message is displayed


    Examples: 
      | name  		  	|  password	  	| 
      | locked_out_user |  secret_sauce | 
