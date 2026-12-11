package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.HashMap;
import java.util.List;

public class CartPage extends BasePage{

  public CartPage(WebDriver driver)
  {
    super(driver);
  }

  private By checkOutButton =  By.id("checkout");
  private By cartSection =  By.className("cart_item");
  private By cartName =  By.className("inventory_item_name");
  private By cartPrice =  By.className("inventory_item_price");
  private By removeButton =  By.xpath(".//button[text()='Remove']");


    public InformationPage checkOut(){
     driver.findElement(checkOutButton).click();
     return new InformationPage(driver);
  }

  public HashMap<String, String> getPricesAndProductNames(){

        HashMap<String, String> productsAndPrices = new HashMap<String, String>();
        List<WebElement>  productsSection = driver.findElements(cartSection);
        productsSection.forEach(e->{
            String productName= e.findElement(cartName).getText();
            String price = e.findElement(cartPrice).getText();
            productsAndPrices.put(productName,price);
        });
        return productsAndPrices;
    }

  public CartPage removeProductByName(String productName){
      List<WebElement> products = driver.findElements(cartSection);
      WebElement productSection = products.stream().filter((e) ->
          e.findElement(cartName).getText().equals(productName)).
              findFirst().get();
      productSection.findElement(removeButton).click();
      return this;
  }

}
