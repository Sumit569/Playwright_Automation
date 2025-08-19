package Playwright_Automation_POM.main.pages;

import com.microsoft.playwright.Page;

public class DashboardVWOPage {


    private final Page page;

    public DashboardVWOPage(Page page){
        this.page = page;
    }

    String dashboardTab = ".tabs-menu-item active";

    public boolean isUserWelcome(){
        return page.waitForSelector(dashboardTab).isVisible();
    }

}
