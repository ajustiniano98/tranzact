package Pages;

import data.Login;
import data.LoginBuilder;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage  extends BasePage{

  public   LoginPage(WebDriver driver)
  {
    super(driver);
  }

  private By username =  By.id("user-name");
  private By password =  By.id("password");
  private By loginButton = By.id("login-button");
  private By errorMessage = By.xpath("//*[@data-test='error']");

  public DashboardPage loginSuccess(){
    Login login = new LoginBuilder().WithValidCredentials().build();
    insertLoginData(login);
    return new DashboardPage(driver);
  }

  public LoginPage loginFailed(){
    Login login = new LoginBuilder().WithInvalidCredentials().build();
    insertLoginData(login);
    return this;
  }

  public void insertLoginData(Login login){
    driver.findElement(username).sendKeys(login.username);
    driver.findElement(password).sendKeys(login.password);
    driver.findElement(loginButton).click();
  }

  public String getErrorMessage() {
    return driver.findElement(errorMessage).getText();
  }
  public boolean isLoginButtonPresent(){
    return driver.findElement(loginButton).isDisplayed();
  }
}
