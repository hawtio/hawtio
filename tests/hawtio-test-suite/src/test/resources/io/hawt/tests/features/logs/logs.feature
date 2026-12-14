@logs @springboot
Feature: Checking the functionality of Logs page.

  Scenario: Check sorting the log levels of Logs
    Given User is on "Logs" page
    When User sets "INFO" log level
    And User sets "DEBUG" log level
    Then Logs table "Level" is filtered by "INFO"
    And User clears all filters

  Scenario Outline: Check searching by a keyword in a Logger and in a Message
    Given User is on "Logs" page
    When User sets "<searchType>" search type and "<keyword>" keyword
    Then Logs table "<searchType>" is filtered by "<keyword>"
    And User clears all filters

    Examples: Search types and keywords
      | searchType | keyword   |
      | Logger     | subject2  |
      | Message    | Exchange  |
