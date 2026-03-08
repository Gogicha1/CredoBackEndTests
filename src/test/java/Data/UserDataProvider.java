package Data;

import org.testng.annotations.DataProvider;

public class UserDataProvider {

    @DataProvider(name = "ageFilterData")
    public Object[][] ageFilterData() {
        return new Object[][]{
                {30, 200},
                {-1, 400}
        };
    }

    @DataProvider(name = "genderFilterData")
    public Object[][] genderFilterData() {
        return new Object[][]{
                {"male", 200},
                {"unknown", 422}
        };
    }
}
