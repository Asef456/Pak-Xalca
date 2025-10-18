Feature: Driver API test

Scenario: Uğurlu Login
    Given Define Uğurlu Login
    And Add base url "http://173.212.239.87:6464/api/Auth"
    And Add endpoint "/Login"
    And Add header parameter key "Content-Type" and value "application/json"
    And Add json body "auth-login-successful-login"
    And Add header Auth parameter key "Authorization" and value from config "apiToken"
    When Send  "POST" method
    Then I should receive status code 200


Scenario: Yanlış Şifrə ilə Login
    Given Define Yanlış Şifrə ilə Login
    And Add base url "http://173.212.239.87:6464/api/Auth"
    And Add endpoint "/Login"
    And Add header parameter key "Content-Type" and value "application/json"
    And Add json body "auth-login-wrong-password"
    And Add header Auth parameter key "Authorization" and value from config "apiToken"
    When Send  "POST" method
    Then I should receive status code 200
