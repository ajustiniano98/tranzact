package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class WebDriverManager {

    public WebDriver driverManager;

    public WebDriver StartDriver() {
        try {
            FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "//src//test//resources//global.properties");
            Properties prop = new Properties();
            prop.load(fis);
            String browser = prop.getProperty("browser");
            if (browser.equals("Chrome")) {
                driverManager = new ChromeDriver();
            }
            if (browser.equals("Firefox")) {
                driverManager = new FirefoxDriver();
            }
            return driverManager;

        } catch (FileNotFoundException e) {
            return null;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }


    }


}
