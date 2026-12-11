package tests;

import Pages.DashboardPage;
import Pages.LoginPage;
import Pages.OverviewPage;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

import java.util.HashMap;

public class OverViewTest extends BaseTest {

    @Test
    public void ProductsAreAddedToTheCart_ProductIsRemovedInCartPage_OverviewIsUpdated() {

        DashboardPage dashboard = base.loginPage().loginSuccess();
        String[] products = {"Sauce Labs Fleece Jacket", "Sauce Labs Onesie"};

        HashMap<String, String> productAndPrices = dashboard.productPage().addCartProductByName(products[0])
                .addCartProductByName(products[1])
                .getPricesByProductNames(products);

        OverviewPage overview = dashboard.selectCartIcon().removeProductByName(products[1])
                .checkOut().insertCheckOutInformation().continueCheckout();

        productAndPrices.remove(products[1]);
        Assertions.assertEquals(overview.getItemTotal(), productAndPrices.get(products[0]));
    }
}
