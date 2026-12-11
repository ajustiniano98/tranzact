package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutCompletePage extends BasePage{

  public CheckoutCompletePage(WebDriver driver)
  {
    super(driver);
  }

  private By thanksMessage =  By.className("complete-header");
  private By confirmationMessage =  By.className("complete-text");



  public String getThanksMessage(){
   return driver.findElement(thanksMessage).getText();
  }
  public String getConfirmationMessage(){
    return driver.findElement(confirmationMessage).getText();
  }

}
