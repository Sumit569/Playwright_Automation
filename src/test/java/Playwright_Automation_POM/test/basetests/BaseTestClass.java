package Playwright_Automation_POM.test.basetests;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.WaitUntilState;

public class BaseTestClass {

    Playwright playwright;
    BrowserType browserType;
    Browser browser;
    BrowserContext context;
    protected Page page;

    public void launchPlaywright(String browserName, String headless) {
        this.playwright = Playwright.create();
        if (!browserName.equalsIgnoreCase("chrome") && !browserName.equalsIgnoreCase("msedge") && !browserName.equalsIgnoreCase("chromium")) {
            if (browserName.equalsIgnoreCase("webkit")) {
                this.browserType = this.playwright.webkit();
            }
        } else {
            this.browserType = this.playwright.chromium();
        }

        if (headless.equalsIgnoreCase("true")) {
            this.browser = this.browserType.launch((new BrowserType.LaunchOptions()).setChannel(browserName).setHeadless(true));
        } else {
            this.browser = this.browserType.launch((new BrowserType.LaunchOptions()).setChannel(browserName).setHeadless(false));
        }

        this.context = this.browser.newContext((new Browser.NewContextOptions()).setViewportSize(1400, 700));
        this.context.close();
        this.page = this.browser.newPage();
        System.out.println("**** Project Browser Name and Version is : " + browserName + " : " + this.browser.version());
    }

    public void launchApplication(String url) {
        this.page.navigate(url, (new Page.NavigateOptions()).setWaitUntil(WaitUntilState.NETWORKIDLE));
        this.page.waitForSelector("[data-qa='cemaxumuwu']");
    }

    public void closePlaywright() {
        this.page.close();
        this.browser.close();
        this.playwright.close();
    }

}
