package com.hrms.framework.base;
import com.microsoft.playwright.*;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;

public class BaseHrmsEngine {
    protected WebDriver seleniumDriver;
    protected Playwright playwright;
    protected Browser playwrightBrowser;
    protected Page playwrightPage;

    public void launchSeleniumSession() {
        seleniumDriver = new ChromeDriver();
        seleniumDriver.manage().window().maximize();
        seleniumDriver.manage.timeouts().implicitlyWait(Duration.ofSeconds(15));
    }
    public void terminateSeleniumSession() { if (seleniumDriver != null) seleniumDriver.quit(); }

    public void launchPlaywrightSession() {
        playwright = Playwright.create();
        playwrightBrowser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(true));
        playwrightPage = playwrightBrowser.newPage();
    }
    public void terminatePlaywrightSession() {
        if (playwrightBrowser != null) playwrightBrowser.close();
        if (playwright != null) playwright.close();
    }
}
