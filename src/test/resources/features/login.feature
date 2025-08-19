Feature: SauceDemo Shopping Flow

  Scenario Outline: Login, add product, and logout
    When User logs in with "<username>" and "<password>"
    Then User should see products page
    When User adds "<product>" to cart
    Then Product "<product>" should be in cart
    When User logs out
    Then User should be on login page

    Examples:
      | username      | password     | product             |
      | standard_user | secret_sauce | Sauce Labs Backpack |
      | standard_user | secret_sauce | Sauce Labs Bike Light |