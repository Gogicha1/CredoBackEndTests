package API;

import io.qameta.allure.Step;
import io.restassured.response.Response;

import static io.restassured.RestAssured.given;

public class ApiCalls {

    private static final String BASE_URL = "http://localhost:8080";

    @Step("Get All Users")
    public Response getUsers() {
        return given()
                .when()
                .get(BASE_URL + "/users");
    }

    @Step("Filter Users By Age")
    public Response getUsersByAge(int age) {
        return given()
                .queryParam("age", age)
                .when()
                .get(BASE_URL + "/users");
    }

    @Step("Filter USers By Gender")
    public Response getUsersByGender(String gender) {
        return given()
                .queryParam("gender", gender)
                .when()
                .get(BASE_URL + "/users");
    }

    @Step("Get Users With Server Error")
    public Response getUsersServerError() {
        return given()
                .baseUri(BASE_URL)
                .when()
                .get("/users/error");
    }
}