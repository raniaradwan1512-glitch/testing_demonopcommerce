package pages;
import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    // Locators -> selectors
    @FindBy(id = "Email")
    private WebElement emailField;

    @FindBy(id = "Password")
    private WebElement passwordField;

    @FindBy(css = "button.login-button")
    private WebElement loginButton;

    @FindBy(css = ".ico-account")
    private WebElement myAccountLink;

    @FindBy(xpath = "//*[contains(text(),'Please enter a valid email address.') or contains(text(),'Login was unsuccessful')]")
    private WebElement loginError;

    // Actions
    public boolean login(String email, String password) {
        setText(emailField, email);
        setText(passwordField, password);
        click(loginButton);
        return isDisplayed(myAccountLink);
    }

    public boolean isLoginSuccessful() {
        return isDisplayed(myAccountLink);
    }
    public boolean notLoginSuccessful() {
        return isDisplayed(loginError);
    }
    public boolean isLoggedIn() {
        return isDisplayed(loginError);
    }
}

