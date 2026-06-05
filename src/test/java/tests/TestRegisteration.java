// src/test/java/tests/TestLogin.java
package tests;

import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.Assert;
import pages.LoginPage;
import pages.RegisterationPage;


public class TestRegisteration extends BaseTest {

    //   Positive Senario TC-REG-01
    @Parameters({"baseUrl", "email", "password", "firstName", "lastName"})
    @Test(priority = 1)
    public void validRegisterTest(String baseUrl,
                                  String email,
                                  String password,
                                  String firstName,
                                  String lastName
                                    ) throws InterruptedException {
        RegisterationPage registerPage = new RegisterationPage(driver);
        registerPage.openUrl(baseUrl);
        registerPage.toRegisterPage();
        registerPage.register( firstName, lastName, email, password);
        if(registerPage.isEmailAlreadyExists()) {
            registerPage.register( firstName, lastName, System.currentTimeMillis()+email, password);
        }

        Assert.assertTrue(
                registerPage.isRegisterSuccessful(),
                "valid registering with valid inputs failed"
        );
    }

    //   Negative Senario TC-REG-02

    @Parameters({"registerUrl"})
    @Test(priority = 2)
    public void invalidRegisterTest(String registerUrl) throws InterruptedException {
        RegisterationPage registerPage = new RegisterationPage(driver);
        registerPage.openUrl(registerUrl);

        registerPage.register("","","","");

        Assert.assertTrue(registerPage.isMissingFieldsAppear(),
                "invalid registering with empty inputs failed"
        );


    }
}