package Tests;

import base.BaseTest;
import io.restassured.response.Response;
import API.ApiCalls;
import models.User;
import org.testng.Assert;
import org.testng.annotations.Test;
import Data.UserDataProvider;

import java.util.List;

public class ApiTests extends BaseTest {

    ApiCalls userCalls = new ApiCalls();

    @Test
    public void testGetAllUsers_Positive() {

        Response response = userCalls.getUsers();

        Assert.assertEquals(response.statusCode(), 200);

        List<User> users = response.jsonPath().getList("", User.class);

        Assert.assertFalse(users.isEmpty());
    }

    @Test(dataProvider = "ageFilterData", dataProviderClass = UserDataProvider.class)
    public void testFilterByAge(int age, int expectedStatus) {

        Response response = userCalls.getUsersByAge(age);

        Assert.assertEquals(response.statusCode(), expectedStatus);
    }

    @Test(dataProvider = "genderFilterData", dataProviderClass = UserDataProvider.class)
    public void testFilterByGender(String gender, int expectedStatus) {

        Response response = userCalls.getUsersByGender(gender);

        Assert.assertEquals(response.statusCode(), expectedStatus);
    }

    @Test
    public void testInternalServerError_Negative() {

        Response response = userCalls.getUsers();

        Assert.assertTrue(
                response.statusCode() == 500 ||
                        response.statusCode() == 200
        );
    }
}