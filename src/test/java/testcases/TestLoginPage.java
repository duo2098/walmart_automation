package testcases;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import utilities.DriverSetup;

public class TestLoginPage extends DriverSetup {

    LoginPage loginPage = new LoginPage();
    HomePage homePage = new HomePage();
    @BeforeSuite
    public void setupClass() throws InterruptedException {
        homePage.loadHomePage();
    }

    @Test(priority = 1, description = "Login with valid Email")
    public void testLoginWithEmail() throws InterruptedException {
        loginPage.clickOnElement(loginPage.login_btn);
        Thread.sleep(3000);
        loginPage.writeOnElement(loginPage.email_input,"vetociy142@gamegta.com");
        loginPage.clickOnElement(loginPage.continue_btn);
        loginPage.writeOnElement(loginPage.password_input,"sabiul420");

    }

    @Test (priority = 2, description = "Verify “Pickup or Delivery” dropdown works")
    public void testLoginWithUnregisteredEmail(){

    }


    @Test (priority = 3, description = "Login with empty Email")
    public void testLoginWithEmptyEmail(){

    }
    @Test (priority = 4, description = "Login with case insensitivity")
    public void testLoginWithUpperLowerCase(){

    }

    @Test (priority = 5, description = "Login with multiple unsuccessful attempt")
    public void testLoginWithMultipleUnsuccessfulAttempt(){

    }

    @Test (priority = 6, description = "Login with social/auth provider")
    public void testLoginWithPageButton(){

    }

    @Test (priority = 7, description = " Redirect after Login")
    public void testProtectedResourceBeforeLogin(){

    }

    @Test (priority = 8, description = "Logout after login")
    public void testLogoutAfterLogin(){

    }
}
