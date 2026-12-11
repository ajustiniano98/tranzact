package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class ProductPage extends BasePage{

  public ProductPage(WebDriver driver)
  {
    super(driver);
  }

  private By productSection =  By.className("inventory_item");
  private By productName =  By.className("inventory_item_name");
  private By addCartButton =  By.xpath(".//button[text()='Add to cart']");
  private By removeButton =  By.xpath(".//button[text()='Remove']");
  private By orderComboBox = By.className("product_sort_container");
  private By productPrice = By.className("inventory_item_price");


  public ProductPage addCartProductByName(String productName){

    WebElement productSection = getProductSectionByProductName(productName);
    productSection.findElement(this.addCartButton).click();
    return this;
  }

  public boolean isDeleteButtonEnabled(String productName){
    WebElement productSection = getProductSectionByProductName(productName);
    return productSection.findElement(this.removeButton).isEnabled();
  }

  private WebElement getProductSectionByProductName(String productName){
    List<WebElement> products = driver.findElements(productSection);
    return products.stream()
            .filter((p) -> p.findElement(this.productName).getText().equals(productName))
            .findFirst()
            .get();
  }

  public ProductPage selectSortingByText(String sortedBy){
    Select orderDdl = new Select(driver.findElement(orderComboBox));
    orderDdl.selectByVisibleText(sortedBy);
    return this;
  }

  public List<Double> getAllPrices(){

    List<WebElement> products = driver.findElements(productSection);
    List<Double> prices = new ArrayList<>();
    products.forEach((p)->{
      Double price = Double.parseDouble(p.findElement(productPrice).getText()
                      .replace('$',' ').trim());
      prices.add(price);
    });
    return prices;
  }

  public HashMap<String, String> getPricesByProductNames(String[] productNames){
    HashMap<String, String> pricesByProductName = new HashMap<String, String>();
    for ( String product : productNames) {
      WebElement productSection = getProductSectionByProductName(product);
      String price = productSection.findElement(productPrice).getText();
      pricesByProductName.put(product,price);
    }
    return pricesByProductName;
  }
}
