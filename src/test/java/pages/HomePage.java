package pages;

import org.openqa.selenium.By;

public class HomePage extends BasePage {
    public String url = "https://www.walmart.com/";




//    public String title = "";

    public void loadHomePage(){
        loadAPage(url);
    }
}
