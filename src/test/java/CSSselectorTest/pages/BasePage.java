package CSSselectorTest.pages;

import org.openqa.selenium.*;

public abstract class BasePage {

    protected WebDriver driver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
    }

    protected void click(By locator) {
        driver.findElement(locator).click();
    }

    protected void type(By locator, String text) {
        driver.findElement(locator).sendKeys(text);
    }

    protected void clearAndType(By locator, String text) {
        WebElement el = driver.findElement(locator);
        el.sendKeys(Keys.CONTROL + "a");
        el.sendKeys(Keys.DELETE);
        el.sendKeys(text);
    }

    public void scrollDown() {
        driver.findElement(By.tagName("body"))
                .sendKeys(Keys.PAGE_DOWN);
    }

    public  void waitSeconds(int seconds) {
        try {
            Thread.sleep(seconds * 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    protected String getText(By locator) {
        return driver.findElement(locator).getText();
    }
}
