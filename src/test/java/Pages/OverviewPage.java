package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OverviewPage extends BasePage{

  public OverviewPage(WebDriver driver)
  {
    super(driver);
  }

  private By finishButton =  By.id("finish");
  private By itemTotal =  By.className("summary_subtotal_label");

  public CheckoutCompletePage finishCheckout(){
    driver.findElement(finishButton).click();
    return new CheckoutCompletePage(driver);
  }

  public String getItemTotal(){
    return driver.findElement(itemTotal).getText().split(":")[1].trim();
  }

}
