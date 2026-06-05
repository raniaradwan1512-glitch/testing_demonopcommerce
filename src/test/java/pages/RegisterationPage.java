package pages;
import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class RegisterationPage extends BasePage {

    public RegisterationPage(WebDriver driver) {
        super(driver);
    }

    // Locators
    @FindBy(id = "FirstName")
    private WebElement FirstNameField;

    @FindBy(id = "LastName")
    private WebElement LastNameField;

    @FindBy(id = "Email")
    private WebElement EmailField;

    @FindBy(id = "Password")
    private WebElement PasswordField;

    @FindBy(id = "ConfirmPassword")
    private WebElement ConfirmPasswordField;

    @FindBy(id = "register-button")
    private WebElement RegisterButton;

    @FindBy(className = "result")
    private WebElement RegisteredMessage;

    @FindBy(className = "ico-register")
    public WebElement ToRegisterPageButton;

    @FindBy(id = "FirstName-error")
    public WebElement FirstNameError;

    @FindBy(id = "LastName-error")
    public WebElement LastNameError;

    @FindBy(id = "Email-error")
    public WebElement EmailError;

    @FindBy(id = "ConfirmPassword-error")
    public WebElement PasswordError;

    @FindBy(xpath = "//*[contains(text(),'The specified email already exists')]")
    private WebElement emailAlreadyExists;


    // Actions
    public void register(String FirstName, String LastName, String Email, String Password ) {
        setText(FirstNameField, FirstName);
        setText(LastNameField, LastName);
        setText(EmailField, Email);
        setText(PasswordField, Password);
        setText(ConfirmPasswordField, Password);
        click(RegisterButton);
    }



    public boolean isRegisterSuccessful() {
        return isDisplayed(RegisteredMessage);
    }

    public void toRegisterPage() { click(ToRegisterPageButton);}

    public boolean isMissingFieldsAppear() {
        return isDisplayed(FirstNameError)&
                isDisplayed(LastNameError)&
                isDisplayed(EmailError)&
                isDisplayed(PasswordError);
    }

    public boolean isEmailAlreadyExists() {
        return isDisplayed(emailAlreadyExists);
    }
}

