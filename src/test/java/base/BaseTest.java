// src/test/java/base/BaseTest.java
package base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.Command;
import org.openqa.selenium.devtools.v148.network.Network;
import org.openqa.selenium.devtools.v148.network.model.Headers;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import java.util.*;

public class BaseTest {

    public ChromeDriver driver;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--disable-notifications");
        options.addArguments("--disable-popup-blocking");
        options.addArguments("--incognito");
        options.addArguments(
                "--disable-blink-features=AutomationControlled",
                "--no-sandbox",
                "--disable-dev-shm-usage",
                "--disable-infobars",
                "--disable-extensions",
                "--start-maximized",
                "--lang=en-US,en;q=0.9"
        );
        options.setExperimentalOption("excludeSwitches",
                List.of("enable-automation", "enable-logging"));
        options.setExperimentalOption("useAutomationExtension", false);

        Map<String, Object> prefs = new HashMap<>();
        prefs.put("credentials_enable_service", false);
        prefs.put("profile.password_manager_enabled", false);
        prefs.put("intl.accept_languages", "en-US,en;q=0.9");
        options.setExperimentalOption("prefs", prefs);

        driver = new ChromeDriver(options);

        // CDP stealth setup
        DevTools devTools = driver.getDevTools();
        devTools.createSession();

        Map<String, Object> scriptParams = new HashMap<>();
        scriptParams.put("source", """
            Object.defineProperty(navigator, 'webdriver', { get: () => undefined });
            Object.defineProperty(navigator, 'plugins',   { get: () => [1, 2, 3, 4, 5] });
            Object.defineProperty(navigator, 'languages', { get: () => ['en-US', 'en'] });
            window.chrome = { runtime: {} };
        """);
        devTools.send(new Command<>(
                "Page.addScriptToEvaluateOnNewDocument",
                scriptParams,
                map -> null
        ));

        devTools.send(Network.enable(
                Optional.empty(), Optional.empty(), Optional.empty(),
                Optional.empty(), Optional.empty()
        ));
        devTools.send(Network.setExtraHTTPHeaders(
                new Headers(Map.of(
                        "Accept-Language", "en-US,en;q=0.9",
                        "Accept-Encoding", "gzip, deflate, br",
                        "Accept",          "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8"
                ))
        ));
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }


}