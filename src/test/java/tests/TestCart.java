// src/test/java/tests/TestLogin.java
package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.LoginPage;
import pages.RegisterationPage;


public class TestCart extends BaseTest {


    //   Positive Senario TC-CART-01
    @Parameters({"loginUrl", "email", "password", "firstName", "lastName"})
    @Test(priority = 1)
    public void validAddToCartTest(String loginUrl,
                                   String email,
                                   String password,
                                   String firstName,
                                   String lastName
    ) throws InterruptedException {
        CartPage cartPage = new CartPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        cartPage.openUrl(loginUrl);

        //The pre-condition
        boolean isLogged = loginPage.login(email, password);
        if(!isLogged) {
            RegisterationPage registerPage = new RegisterationPage(driver);
            registerPage.toRegisterPage();
            registerPage.register( firstName, lastName, email, password);
        }

        cartPage.moveToCart();
        if (cartPage.isCartContainItems()) {
            cartPage.emptyCart();
        }
        cartPage.moveToProduct();
        CartPage.ProductInfo info = cartPage.addToCart("1");
        cartPage.moveToCart();
        Assert.assertTrue(cartPage.isAdded(info),
                "adding to cart faild, there might be descrepencies in the product info"
        );
    }

    //   Positive Senario TC-CART-02
    @Parameters({"loginUrl", "email", "password", "firstName", "lastName"})
    @Test(priority = 2)
    public void updateProductTest(String loginUrl,
                                  String email,
                                  String password,
                                  String firstName,
                                  String lastName
    ) throws InterruptedException {

        CartPage cartPage = new CartPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        cartPage.openUrl(loginUrl);

        //The pre-condition
        boolean isLogged = loginPage.login(email, password);
        if(!isLogged) {
            RegisterationPage registerPage = new RegisterationPage(driver);
            registerPage.toRegisterPage();
            registerPage.register(firstName, lastName, email, password);
        }
        cartPage.moveToCart();
        if(!cartPage.isCartContainItems()) {
            cartPage.moveToProduct();
            cartPage.addToCart("1");
            cartPage.moveToCart();
        }

        Assert.assertTrue(cartPage.changeQuantity("3"),
                "updating the product test failed"
                );
    }


    //   Negative Senario TC-CART-03
    @Parameters({"loginUrl", "email", "password", "firstName", "lastName"})
    @Test(priority = 3)
    public void removeProductTest(String loginUrl,
                                  String email,
                                  String password,
                                  String firstName,
                                  String lastName
    ) throws InterruptedException {

        CartPage cartPage = new CartPage(driver);
        LoginPage loginPage = new LoginPage(driver);
        cartPage.openUrl(loginUrl);

        //The pre-condition
        boolean isLogged = loginPage.login(email, password);
        if(!isLogged)
        {
            RegisterationPage registerPage = new RegisterationPage(driver);
            registerPage.toRegisterPage();
            registerPage.register( firstName, lastName, email, password);
        }

        cartPage.moveToCart();
        if (!cartPage.isCartContainItems()) {
            cartPage.moveToProduct();
            cartPage.addToCart("1");

        }

        cartPage.emptyCart();

        Assert.assertTrue(cartPage.isCartEmpty(),
                "removing product test failed, not removed"
        );

    }



}

