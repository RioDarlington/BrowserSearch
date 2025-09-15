Feature: This feature will register and delete an account.

  #    Background
  Background:
    Given i have opened a browser


  #    DuckDuckGo
  Scenario: I Search DuckDuckGo.
    When i navigate to "https://duckduckgo.com/"
    Given i search duckduckgo for
    |raccoon pictures|
    Then i should see duckduckgo results

  Scenario: I Search Google.
    When i navigate to "https://google.com/"
    Given i search google for
      |raccoon pictures|
    Then i should see google results

  Scenario: I Search Yandex.
    When i navigate to "https://yandex.com/"
    Given i search yandex for
      |raccoon pictures|
    Then i should see yandex results


