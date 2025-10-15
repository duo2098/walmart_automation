package pages;

import org.openqa.selenium.By;

public class LoginPage extends BasePage {

    public By login_btn = By.xpath("//ul[@class='css-eOLFUs']//a[@aria-label='Log in to your Uber account'][normalize-space()='Log in']");
//    public By login_btn = By.xpath("//ul[@class='css-eOLFUs']//li[4]");

    public By email_input = By.xpath("//input[@id='PHONE_NUMBER_or_EMAIL_ADDRESS']");
    public By continue_btn = By.xpath("//button[@id='forward-button']");
    public By  password_input = By.xpath("//div[@class=\"ae af el\"]//input[@id=\"PASSWORD\"]");


}
