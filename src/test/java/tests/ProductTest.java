package tests;

import Pages.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ProductTest extends BaseTest {

    @Test
    public void OrderPriceLowToHighIsSelected_ProductsInAscPriceOrderAreDisplayed() {
        List<Double> pricesSorted = new ArrayList<>();
        DashboardPage dashboard = base.loginPage().loginSuccess();

        List<Double> prices = dashboard.productPage().selectSortingByText("Price (low to high)")
                .getAllPrices();
        pricesSorted.addAll(prices);
        Collections.sort(pricesSorted);

        Assertions.assertEquals(prices, pricesSorted);
    }

    @Test
    public void ProductsAreAdded_RemoveButtonIsEnabled() {

        ProductPage product = base.loginPage().loginSuccess().productPage()
                .addCartProductByName("Sauce Labs Fleece Jacket")
                .addCartProductByName("Sauce Labs Onesie");

        Assertions.assertEquals(true, product.isDeleteButtonEnabled("Sauce Labs Fleece Jacket"));
        Assertions.assertEquals(true, product.isDeleteButtonEnabled("Sauce Labs Onesie"));
    }
}
