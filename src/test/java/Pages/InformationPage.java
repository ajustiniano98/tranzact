package Pages;

import data.Information;
import data.InformationBuilder;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InformationPage extends BasePage{

  public InformationPage(WebDriver driver)
  {
    super(driver);
  }

  private By firstName =  By.id("first-name");
  private By lastName =  By.id("last-name");
  private By postalCode =  By.id("postal-code");
  private By continueButton =  By.id("continue");

  public InformationPage insertCheckOutInformation(){
    Information info = new InformationBuilder().WithRandomData().build();
    driver.findElement(firstName).sendKeys(info.name);
    driver.findElement(lastName).sendKeys(info.lastName);
    driver.findElement(postalCode).sendKeys(info.zipCode);
    return this;
  }

  public OverviewPage continueCheckout(){
    driver.findElement(continueButton).click();
    return new OverviewPage(driver);
  }
}
