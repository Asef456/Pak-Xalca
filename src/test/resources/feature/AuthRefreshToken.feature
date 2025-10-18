Feature: Auth Refresh Token API test

Scenario: Uğurlu Refresh Token Yenilənməsi
    Given Define Uğurlu Refresh Token Yenilənməsi
    And Add base url "http://173.212.239.87:6464/api/Auth"
    And Add endpoint "/RefreshToken"
    And Add header parameter key "Content-Type" and value "application/json"
    And Add json body "auth-refresh-token-success-login"
    And Add header Auth parameter key "Authorization" and value from config "apiToken"
    When Send  "POST" method
    Then I should receive status code 200


 Scenario: Yanlış userId ilə Refresh Token istəyi
     Given Define Yanlış userId ilə Refresh Token istəyi
     And Add base url "http://173.212.239.87:6464/api/Auth"
     And Add endpoint "/RefreshToken"
     And Add header parameter key "Content-Type" and value "application/json"
     And Add json body "auth-refresh-token-success-login"
     And Add header Auth parameter key "Authorization" and value from config "apiToken"
     When Send  "POST" method
     Then I should receive status code 400