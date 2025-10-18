package steps;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import utils.ConfigReader;
import utils.JsonReader;


public class ApiTest {
    public RequestSpecification request;


    public Response response;


    public String url;

    public String endpoint;


    @Given("Define Get List'in alınması")
    public void defind_new_request() {
        request = RestAssured.given().log().all();
    }

    @And("Add base url {string}")
    public void add_base_url(String url) {
        this.url = url;
    }

    @And("Add header Auth parameter key {string} and value from config {string}")
    public void add_header_auth_parameter_key_and_value_from_config(String key, String propertyKey) {
        String value = ConfigReader.get(propertyKey);
        request.header(key, value);
    }



    @And("Add endpoint {string}")
    public void add_endpoint(String endpoint) {
        this.endpoint = url + endpoint;
    }

    @And("Add header parameter key {string} and value {string}")
    public void add_header_parameter_key(String key, String value) {
        request.header(key, value);

    }

    @And("Add header Auth parameter key {string} and value {string}")
    public void add_header_parameter_key_auth(String key, String value) {
        request.header(key, value);
    }

    @And("Add json body {string}")
    public void add_json_body(String fileName) {
        String jsonBody = JsonReader.readFromJson(fileName);
        request.body(jsonBody);

    }

    @When("Send  {string} method")
    public void send_method(String method) {
        switch (method.toUpperCase()) {
            case "GET":
                response = request.when().get(endpoint);
                break;
            case "POST":
                response = request.when().post(endpoint);
                break;
            case "PUT":
                response = request.when().put(endpoint);
                break;
            default:
                throw new IllegalArgumentException("method type not found");
        }
    }


    @Then("I should receive status code {int}")
    public void check_status_code(int statusCode) {
        response.then().statusCode(statusCode);
        System.out.println(response.getBody().asPrettyString());
    }

    @Given("Define Uğurlu halı")
    public void define_success_case() {
        request = RestAssured.given().log().all();
    }

    @Given("Define Mövcud məlumatı təkrar əlavə etmək")
    public void define_duplicate_data() {
        request = RestAssured.given().log().all();
    }

    @Given("Define Valid update uğurlu halı")
    public void define_valid_update_success_case() {
        request = RestAssured.given().log().all();
    }

    @Given("Define Mövcud olmayan İD-ilə yeniləmə")
    public void define_nonexistent_id_update() {
        request = RestAssured.given().log().all();
    }

    @Given("Define Driver listini əldə edilmə")
    public void define_driver_list_get() {
        request = RestAssured.given().log().all();
    }

    @Given("Define Id göndərilmədən sorğu")
    public void define_request_without_id() {
        request = RestAssured.given().log().all();
    }

    @Given("Define Uğurlu sürücü əlavə etmə")
    public void define_successful_driver_insert() {
        request = RestAssured.given().log().all();
    }

    @Given("Define Eyni code ilə təkrar əlavə")
    public void define_duplicate_driver_insert() {
        request = RestAssured.given().log().all();
    }

    @Given("Define Driver məlumatlarının uğurlu yenilənməsi")
    public void define_successful_driver_update() {
        request = RestAssured.given().log().all();
    }

    @Given("Define Code sahəsi boş olduqda")
    public void define_driver_code_empty() {
        request = RestAssured.given().log().all();
    }

    @Given("Define Ekspeditor hesabatı listini əldə edilmə")
    public void define_expeditor_report_list() {
        request = RestAssured.given().log().all();
    }

    @Given("Define Mövcud olmayan ID ilə sorğu")
    public void define_nonexistent_id_request() {
        request = RestAssured.given().log().all();
    }
    @Given("Define Düzgün məlumatlarla uğurlu insert")
    public void define_successful_insert_with_valid_data() {
        request = RestAssured.given().log().all();
    }
    @Given("Define driverId boş və ya 0 göndərilməsi")
    public void define_driverId_empty_or_zero() {
        request = RestAssured.given().log().all();
    }
    @Given("Define Düzgün məlumatlarla uğurlu update")
    public void define_successful_update_with_valid_data() {
        request = RestAssured.given().log().all();
    }
    @Given("Define Mövcud olmayan id ilə update")
    public void define_update_with_nonexistent_id() {
        request = RestAssured.given().log().all();
    }
    @Given("Define Uğurlu Login")
    public void define_successful_login() {
        request = RestAssured.given().log().all();
    }
    @Given("Define Yanlış Şifrə ilə Login")
    public void define_login_with_wrong_password() {
        request = RestAssured.given().log().all();
    }
    @Given("Define Uğurlu Refresh Token Yenilənməsi")
    public void define_successful_refresh_token_update() {
        request = RestAssured.given().log().all();
    }
    @Given("Define Yanlış userId ilə Refresh Token istəyi")
    public void define_refresh_token_request_with_wrong_user_id() {
        request = RestAssured.given().log().all();
    }
}





