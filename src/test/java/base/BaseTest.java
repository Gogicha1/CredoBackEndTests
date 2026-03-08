package base;

import DB.DBManager;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;
import wiremock.WireMockManager;

public class BaseTest {
    @BeforeSuite
    public void setup() {
        WireMockManager.startServer();

    }

    @AfterSuite
    public void tearDown() {
        WireMockManager.stopServer();

    }

    @AfterMethod
    public void saveResult(ITestResult result) {
        String testName = result.getMethod().getMethodName();
        String status = result.isSuccess() ? "PASSED" : "FAILED";

        DBManager.saveResult(testName, status);
    }
}