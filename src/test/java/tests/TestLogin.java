// src/test/java/tests/TestLogin.java
package tests;

import base.BaseTest;
import org.testng.Assert;
import pages.LoginPage;
import org.testng.annotations.Test;
import org.testng.annotations.Parameters;

public class TestLogin extends BaseTest {

    //  Positive Senario TC-LOG-01

    @Parameters({"loginUrl", "email", "password"})
    @Test
    public void validLoginTest(String loginUrl, String email, String password) throws InterruptedException {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.openUrl(loginUrl);
        loginPage.login(email, password);
        Assert.assertTrue(loginPage.isLoginSuccessful(),
                "valid login with valid data failed"
        );

    }



    //   Negative Senario TC-LOG-02
    @Parameters({"loginUrl", "email", "password"})
    @Test
    public void invalidLoginTest(String loginUrl, String email, String password) throws InterruptedException {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.openUrl(loginUrl);
        loginPage.login(email+"_", password+"_");
        Assert.assertTrue(loginPage.notLoginSuccessful(),
                "invalid login with invalid data failed"
        );

    }
}

