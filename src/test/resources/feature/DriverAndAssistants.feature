Feature: Driver And Assistants API test

  Scenario: Get List'in alınması
   #Given Define new request
   #And Add base url "http://173.212.239.87:6464/api/DriverAndAssistants"
   #And Add endpoint "/List"
   #And Add header parameter key "Content-Type" and "application/json"
   #And Add json body "jsonBody"
   #When Send  "GET" method
   #Then I should receive status code 200
   #Then Check response contains "SUCCESS"

   Given Define Get List'in alınması
   And Add base url "http://173.212.239.87:6464/api/DriverAndAssistants"
   And Add endpoint "/List"
   And Add header parameter key "Content-Type" and value "application/json"
   And Add header Auth parameter key "Authorization" and value from config "apiToken"
   When Send  "GET" method
   Then I should receive status code 200

Scenario: Valid name ilə uğurlu hal
   Given Define Uğurlu halı
   And Add base url "http://173.212.239.87:6464/api/DriverAndAssistants"
   And Add endpoint "/Insert"
   And Add header parameter key "Content-Type" and value "application/json"
   And Add json body "driver-and-assistants-success.json"
   And Add header Auth parameter key "Authorization" and value from config "apiToken"
   When Send  "POST" method
   Then I should receive status code 200

Scenario: Mövcud məlumatı təkrar əlavə etmək
   Given Define Mövcud məlumatı təkrar əlavə etmək
   And Add base url "http://173.212.239.87:6464/api/DriverAndAssistants"
   And Add endpoint "/Insert"
   And Add header parameter key "Content-Type" and value "application/json"
   And Add json body "driver-and-assistants-success.json"
   And Add header Auth parameter key "Authorization" and value from config "apiToken"
   When Send  "POST" method
   Then I should receive status code 400


Scenario: Valid update uğurlu halı
   Given Define Valid update uğurlu halı
   And Add base url "http://173.212.239.87:6464/api/DriverAndAssistants"
   And Add endpoint "/Update"
   And Add header parameter key "Content-Type" and value "application/json"
   And Add json body "driver-and-assistants-update-success"
   And Add header Auth parameter key "Authorization" and value from config "apiToken"
   When Send  "PUT" method
   Then I should receive status code 200


Scenario: Mövcud olmayan İD-ilə yeniləmə
   Given Define Mövcud olmayan İD-ilə yeniləmə
   And Add base url "http://173.212.239.87:6464/api/DriverAndAssistants"
   And Add endpoint "/Update"
   And Add header parameter key "Content-Type" and value "application/json"
   And Add json body "driver-and-assistants-update-nonexistent_id"
   And Add header Auth parameter key "Authorization" and value from config "apiToken"
   When Send  "PUT" method
   Then I should receive status code 400
