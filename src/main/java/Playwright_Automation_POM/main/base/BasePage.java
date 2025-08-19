package Playwright_Automation_POM.main.base;

import com.microsoft.playwright.*;

public class BasePage {

    Playwright playwright;
    BrowserType browserType;
    Browser browser;
    BrowserContext context;
    Page page;

    public void launchPlaywright(String browserName, String headless){
        playwright = Playwright.create();
        if(browserName.equalsIgnoreCase("chrome") || browserName.equalsIgnoreCase("msedge") ||
        browserName.equalsIgnoreCase("chromium")){
            browserType.playwright.chromium();
        } else if (browserName.equalsIgnoreCase("webkit")) {
            browserType.playwright.webkit();
        }
        if (headless.equalsIgnoreCase("true")){
            browser = browserType.launch(new BrowserType.LaunchOptions().setChannel(browserName).setHeadless(true));
        }else {
            browser = browserType.launch(new BrowserType.LaunchOptions().setChannel(browserName).setHeadless(false));
        }
        context = browser.newContext(new Browser.NewContextOptions().setViewportSize(1400, 700));
        context.close();
        page = browser.newPage();
        System.out.println("Project Browser Name and Version is : " + browserName + " : " + browser.version());
    }
}
