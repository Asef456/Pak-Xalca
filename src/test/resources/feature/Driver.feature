Feature: Driver API test

Scenario: Driver listini əldə edilmə
   Given Define Driver listini əldə edilmə
   And Add base url "http://173.212.239.87:6464/api/Driver"
   And Add endpoint "/List"
   And Add header parameter key "Content-Type" and value "application/json"
   And Add header Auth parameter key "Authorization" and value from config "apiToken"
   When Send  "GET" method
   Then I should receive status code 200

Scenario: Id göndərilmədən sorğu
   Given Define Id göndərilmədən sorğu
   And Add base url "http://173.212.239.87:6464/api/Driver"
   And Add endpoint "/GetById?Id="
   And Add header parameter key "Content-Type" and value "application/json"
   And Add header Auth parameter key "Authorization" and value from config "apiToken"
   When Send  "GET" method
   Then I should receive status code 400


Scenario: Uğurlu sürücü əlavə etmə
   Given Define Uğurlu sürücü əlavə etmə
   And Add base url "http://173.212.239.87:6464/api/Driver"
   And Add endpoint "/Insert"
   And Add header parameter key "Content-Type" and value "application/json"
   And Add json body "driver-insert-driver-success"
   And Add header Auth parameter key "Authorization" and value from config "apiToken"
   When Send  "POST" method
   Then I should receive status code 201


Scenario: Eyni code ilə təkrar əlavə
   Given Define Eyni code ilə təkrar əlavə
   And Add base url "http://173.212.239.87:6464/api/Driver"
   And Add endpoint "/Insert"
   And Add header parameter key "Content-Type" and value "application/json"
   And Add json body "driver-insert-duplicate"
   And Add header Auth parameter key "Authorization" and value from config "apiToken"
   When Send  "POST" method
   Then I should receive status code 400


Scenario: Driver məlumatlarının uğurlu yenilənməsi
   Given Define Driver məlumatlarının uğurlu yenilənməsi
   And Add base url "http://173.212.239.87:6464/api/Driver"
   And Add endpoint "/Update"
   And Add header parameter key "Content-Type" and value "application/json"
   And Add json body "driver-update-success"
   And Add header Auth parameter key "Authorization" and value from config "apiToken"
   When Send  "PUT" method
   Then I should receive status code 200


Scenario: Code sahəsi boş olduqda
   Given Define Code sahəsi boş olduqda
   And Add base url "http://173.212.239.87:6464/api/Driver"
   And Add endpoint "/Update"
   And Add header parameter key "Content-Type" and value "application/json"
   And Add json body "driver-update-code-empty"
   And Add header Auth parameter key "Authorization" and value from config "apiToken"
   When Send  "PUT" method
   Then I should receive status code 400
