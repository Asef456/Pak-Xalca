Feature: Driver And Assistants API test

Scenario:Ekspeditor hesabatı listini əldə edilmə
   Given Define Ekspeditor hesabatı listini əldə edilmə
   And Add base url "http://173.212.239.87:6464/api/ExpeditorReportSettings"
   And Add endpoint "/List"
   And Add header parameter key "Content-Type" and value "application/json"
   And Add header Auth parameter key "Authorization" and value from config "apiToken"
   When Send  "GET" method
   Then I should receive status code 200


Scenario:Mövcud olmayan ID ilə sorğu
   Given Define Mövcud olmayan ID ilə sorğu
   And Add base url "http://173.212.239.87:6464/api/ExpeditorReportSettings"
   And Add endpoint "/GetById?Id=555"
   And Add header parameter key "Content-Type" and value "application/json"
   And Add header Auth parameter key "Authorization" and value from config "apiToken"
   When Send  "GET" method
   Then I should receive status code 200


Scenario:Düzgün məlumatlarla uğurlu insert
    Given Define Düzgün məlumatlarla uğurlu insert
    And Add base url "http://173.212.239.87:6464/api/ExpeditorReportSettings"
    And Add endpoint "/Insert"
    And Add header parameter key "Content-Type" and value "application/json"
    And Add json body "expeditor-report-settings-success-insert"
    And Add header Auth parameter key "Authorization" and value from config "apiToken"
    When Send  "POST" method
    Then I should receive status code 201


Scenario:driverId boş və ya 0 göndərilməsi
    Given Define driverId boş və ya 0 göndərilməsi
    And Add base url "http://173.212.239.87:6464/api/ExpeditorReportSettings"
    And Add endpoint "/Insert"
    And Add header parameter key "Content-Type" and value "application/json"
    And Add json body "expeditor-report-settings-zero-insert"
    And Add header Auth parameter key "Authorization" and value from config "apiToken"
    When Send  "POST" method
    Then I should receive status code 400


Scenario:Düzgün məlumatlarla uğurlu update
    Given Define Düzgün məlumatlarla uğurlu update
    And Add base url "http://173.212.239.87:6464/api/ExpeditorReportSettings"
    And Add endpoint "/Update"
    And Add header parameter key "Content-Type" and value "application/json"
    And Add json body "expeditor-report-settings-successful-update"
    And Add header Auth parameter key "Authorization" and value from config "apiToken"
    When Send  "PUT" method
    Then I should receive status code 200


Scenario:Mövcud olmayan id ilə update
    Given Define Mövcud olmayan id ilə update
    And Add base url "http://173.212.239.87:6464/api/ExpeditorReportSettings"
    And Add endpoint "/Update"
    And Add header parameter key "Content-Type" and value "application/json"
    And Add json body "expeditor-report-settings-nonexistent-id-update"
    And Add header Auth parameter key "Authorization" and value from config "apiToken"
    When Send  "PUT" method
    Then I should receive status code 400

