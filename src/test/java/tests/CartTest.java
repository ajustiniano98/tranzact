package tests;

import Pages.DashboardPage;
import Pages.LoginPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.HashMap;

public class CartTest extends BaseTest {

    @Test
    public void ProductsAreAddedToTheCart_GoToCartPage_SameProductsAndPricesAreDisplayed() {

        DashboardPage dashboard = base.loginPage().loginSuccess();
        String[] products = {"Sauce Labs Fleece Jacket", "Sauce Labs Onesie"};

        HashMap<String, String> productAndPrice = dashboard.productPage()
                .addCartProductByName(products[0])
                .addCartProductByName(products[1])
                .getPricesByProductNames(products);

        HashMap<String, String> productAndPriceOnCartPage = dashboard.selectCartIcon().getPricesAndProductNames();

        Assertions.assertEquals(2, dashboard.getCartBadgeQuantity());
        Assertions.assertEquals(productAndPrice, productAndPriceOnCartPage);
    }

    @Test
    public void ProductsAreAddedToTheCart_ProductIsRemovedInCartPage_CartBadgeIsUpdated() {

        DashboardPage dashboard = base.loginPage().loginSuccess();
        String[] products = {"Sauce Labs Fleece Jacket", "Sauce Labs Onesie"};

        dashboard.productPage().addCartProductByName(products[0])
                .addCartProductByName(products[1]);
        Integer beforeToRemove = dashboard.getCartBadgeQuantity();

        dashboard.selectCartIcon().removeProductByName(products[1]);
        Integer afterToRemove = dashboard.getCartBadgeQuantity();

        Assertions.assertEquals(afterToRemove, beforeToRemove - 1);
    }
}
