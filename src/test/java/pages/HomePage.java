package pages;

import org.openqa.selenium.By;

public class HomePage extends BasePage {
    public String url = "https://www.uber.com/global/en/sign-in/";




    public String title = "";

    public void loadHomePage(){
        loadAPage(url);
    }
}
