package tests;

import Pages.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CompleteCheckoutTest extends BaseTest {

    @Test
    public void AddProduct_CompleteCheckout_SuccessMessagesAreDisplayed() {

        DashboardPage dashboard = base.loginPage().loginSuccess();

        dashboard.productPage().addCartProductByName("Sauce Labs Bike Light");
        CheckoutCompletePage complete = dashboard.selectCartIcon().checkOut()
                .insertCheckOutInformation().continueCheckout()
                .finishCheckout();

        Assertions.assertEquals("Thank you for your order!", complete.getThanksMessage());
        Assertions.assertEquals("Your order has been dispatched, and will arrive just as fast as the" +
                " pony can get there!", complete.getConfirmationMessage());
    }

}
