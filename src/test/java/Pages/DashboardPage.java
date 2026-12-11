package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.time.temporal.ChronoUnit;

public class DashboardPage extends BasePage{

  public DashboardPage(WebDriver driver)
  {
    super(driver);
  }

  private By headerLogo =  By.className("app_logo");
  private By cartIcon =  By.id("shopping_cart_container");
  private By cartBadge =  By.className("shopping_cart_badge");
  private By menuBurger =  By.id("react-burger-menu-btn");
  private By logOut =  By.id("logout_sidebar_link");

  public String getHeaderLogoText(){
    return  driver.findElement(headerLogo).getText();
  }

  public CartPage selectCartIcon(){
    driver.findElement(cartIcon).click();
    return new CartPage(driver);
  }

  public LoginPage logOut(){
    driver.findElement(menuBurger).click();
    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    wait.until(d-> driver.findElement(logOut).isDisplayed());
    driver.findElement(logOut).click();
    return new LoginPage(driver);
  }
   public ProductPage productPage(){
    return new ProductPage(driver);
   }

   public Integer getCartBadgeQuantity(){
     return Integer.parseInt(driver.findElement(cartBadge).getText());
   }


}
