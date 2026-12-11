package Pages;

import org.openqa.selenium.WebDriver;
import utils.WebDriverManager;

public class BasePage {
    public WebDriver driver;

    public BasePage(WebDriver driver) {
      this.driver = driver;
    }

    public LoginPage loginPage(){
        return new LoginPage(driver);
    }



}
