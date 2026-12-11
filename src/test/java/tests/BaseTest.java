package tests;

import Pages.BasePage;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import utils.WebDriverManager;

public class BaseTest {

    public WebDriver driver;
    public BasePage base;

    @BeforeEach

    public void StartDriver(){
        driver = DefineDriver();
        base = new BasePage(driver);
        Navigate();
    }

    public WebDriver DefineDriver(){
        WebDriverManager driverManager = new WebDriverManager();
        driver= driverManager.StartDriver();
        return driver;
    }

    public void Navigate(){
        driver.navigate().to("https://www.saucedemo.com");
    }

    @AfterEach
    public void QuitDriver(){
        driver.quit();

    }
}
