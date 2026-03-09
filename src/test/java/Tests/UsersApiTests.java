package Tests;

import Utils.JsonUtil;
import base.BaseTest;
import io.qameta.allure.Description;
import io.restassured.response.Response;
import API.ApiCalls;
import models.User;
import org.testng.annotations.Test;
import Data.UserDataProvider;

import java.util.List;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;

public class UsersApiTests extends BaseTest {

    ApiCalls userCalls = new ApiCalls();

    @Test
    @Description("Get All Users Positive")
    public void testGetAllUsers_Positive() {
        Response response = userCalls.getUsers();

        assertEquals(response.statusCode(), 200);

        List<User> users = JsonUtil.parseUsers(response.getBody().asString());

        assertFalse(users.isEmpty());
    }

    @Test(dataProvider = "ageFilterData", dataProviderClass = UserDataProvider.class)
    @Description("Filter Users With Age")
    public void testFilterByAge(int age, int expectedStatus) {
        Response response = userCalls.getUsersByAge(age);

        assertEquals(response.statusCode(), expectedStatus);
        if (expectedStatus == 200) {
            List<User> users = JsonUtil.parseUsers(response.getBody().asString());
            assertFalse(users.isEmpty());
        }
    }

    @Test(dataProvider = "genderFilterData", dataProviderClass = UserDataProvider.class)
    @Description("Filter Users By Gender")
    public void testFilterByGender(String gender, int expectedStatus) {
        Response response = userCalls.getUsersByGender(gender);

        assertEquals(response.statusCode(), expectedStatus);
        if (expectedStatus == 200) {
            List<User> users = JsonUtil.parseUsers(response.getBody().asString());
            assertFalse(users.isEmpty());
        }
    }

    @Test
    @Description("Get Internal Server Error of Getting Users")
    public void testInternalServerError() {
        Response response = userCalls.getUsersServerError();

        assertEquals(response.statusCode(), 500);
    }
}