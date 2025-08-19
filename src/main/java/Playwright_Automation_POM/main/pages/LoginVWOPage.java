package Playwright_Automation_POM.main.pages;

import com.microsoft.playwright.Page;

public class LoginVWOPage {

    private final Page page;

    public LoginVWOPage(Page page){
        this.page = page;
    }

    String userName = "#login-username";
    String password = "#login-password";
    String submitButton = "span[data-qa='ezazsuguuy']";

    public void setUserName(String inputUserName){
        page.fill(userName, inputUserName);
    }

    public void setPassword(String inputPassword){
        page.fill(password, inputPassword);
    }

    public void performLogin(String usr, String pswd){
        setUserName(usr);
        setPassword(pswd);
        page.click(submitButton);
    }

}
