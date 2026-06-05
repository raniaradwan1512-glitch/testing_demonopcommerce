package base;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.FindBy;
import utils.ConfigReader;

import java.time.Duration;

public class BasePage {


    protected WebDriver driver;
    protected WebDriverWait wait;
    protected Long waitTime;


    @FindBy(xpath = "//img[@alt='nopCommerce demo store']")
    private WebElement logo;

    // Constructor
    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.waitTime = ConfigReader.getLong("waitTime");
        PageFactory.initElements(driver, this);
    }

    // Click method with wait
    public void click(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();
    }

    // Send keys method with wait
    public void setText(WebElement element, String text) {
        wait.until(ExpectedConditions.visibilityOf(element));
        element.clear();
        element.sendKeys(Keys.CONTROL + "a");
        element.sendKeys(Keys.DELETE);
        element.sendKeys(text);
    }

    // Send keys method with wait
    public void setTextEnter(WebElement element, String text) throws InterruptedException {
        wait.until(ExpectedConditions.visibilityOf(element));
        element.clear();
        element.sendKeys(Keys.CONTROL + "a");
        element.sendKeys(Keys.DELETE);
        element.sendKeys(text);
        element.sendKeys(Keys.ENTER);
//        Thread.sleep(1000);
    }

    public void refreshPage() {
        driver.navigate().refresh();
    }

    public void refreshPage(WebElement element) {
        driver.navigate().refresh();
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    // Get text method
    public String getText(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
        return element.getText();
    }

    // Get value method
    public String getValue(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
        return element.getAttribute("value");
    }

    // Check if element is displayed
    public boolean isDisplayed(WebElement element) {
        try {
            wait.until(ExpectedConditions.visibilityOf(element));
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public void waitForLogo() {
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("img[alt='nopCommerce demo store']")
                )
        );
    }

    public void openUrl(String url) throws InterruptedException {

        // used .sleep just to wait until the page load and pypass the
        // human verification, when trying to wait for element to be visible
        // the human verification catch it.
        driver.get(url);
        Thread.sleep(waitTime);
        for (int i = 0; i < 3; i++) {
            if (!isDisplayed(logo)) {
                refreshPage();
                Thread.sleep(waitTime);
            } else {
                break;
            }
        }
    }
}
