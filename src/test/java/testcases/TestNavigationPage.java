package testcases;

import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.NavigationPage;
import utilities.DriverSetup;

public class TestNavigationPage extends DriverSetup {
    HomePage homePage = new HomePage();
    NavigationPage navigationPage = new NavigationPage();

    @BeforeSuite
    public void setupClass() throws InterruptedException {
        homePage.loadHomePage();
    }

    @Test (priority = 1, description = "Verify “Pickup or Delivery” dropdown works")
    public void testNavigationDropdown(){
        navigationPage.clickOnElement(navigationPage.Pickup_Dropdown_btn);
    }
}
