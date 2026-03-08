package API;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class ApiCalls {

    private static final String BASE_URL = "http://localhost:8080";

    public Response getUsers() {
        return RestAssured
                .given()
                .when()
                .get(BASE_URL + "/users");
    }

    public Response getUsersByAge(int age) {
        return RestAssured
                .given()
                .queryParam("age", age)
                .when()
                .get(BASE_URL + "/users");
    }

    public Response getUsersByGender(String gender) {
        return RestAssured
                .given()
                .queryParam("gender", gender)
                .when()
                .get(BASE_URL + "/users");
    }
}