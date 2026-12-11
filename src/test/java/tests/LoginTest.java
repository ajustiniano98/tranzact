package tests;

import Pages.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class LoginTest extends BaseTest {


    @Test
    public void EnterValidCredentials_Login_DashboardIsDisplayed() {

        DashboardPage dashboard = base.loginPage().loginSuccess();
        Assertions.assertEquals("Swag Labs", dashboard.getHeaderLogoText());
    }

    @Test
    public void EnterLockedCredentials_Login_ErrorMessageIsDisplayed() {

        LoginPage login = base.loginPage().loginFailed();
        Assertions.assertEquals("Epic sadface: Sorry, this user has been locked out.",
                login.getErrorMessage());
    }


    @Test
    public void LogOutIsDone_LoginPageIsDisplayed() {

        LoginPage login = base.loginPage().loginSuccess().logOut();
        Assertions.assertEquals(true, login.isLoginButtonPresent());
    }
}