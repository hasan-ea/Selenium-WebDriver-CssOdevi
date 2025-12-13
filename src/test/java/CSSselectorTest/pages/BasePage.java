package CSSselectorTest.pages;

import org.openqa.selenium.*;

// Tüm Page sınıfları için ortak metotları içeren temel sınıf
public abstract class BasePage {

    protected WebDriver driver;

    public BasePage(WebDriver driver) {
        this.driver = driver;
    }

    // Verilen elemente tıklar
    protected void click(By locator) {
        driver.findElement(locator).click();
    }

    // Verilen elemente metin yazar
    protected void type(By locator, String text) {
        driver.findElement(locator).sendKeys(text);
    }

    // Input alanını temizler ve yeni metin yazar
    protected void clearAndType(By locator, String text) {
        WebElement el = driver.findElement(locator);
        el.sendKeys(Keys.CONTROL + "a");
        el.sendKeys(Keys.DELETE);
        el.sendKeys(text);
    }

    // Sayfayı aşağı kaydırır
    public void scrollDown() {
        driver.findElement(By.tagName("body"))
                .sendKeys(Keys.PAGE_DOWN);
    }

    // Belirtilen süre kadar bekler
    public void waitSeconds(int seconds) {
        try {
            Thread.sleep(seconds * 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // Verilen elementin ekranda görünen text bilgisini döndürür
    protected String getText(By locator) {
        return driver.findElement(locator).getText();
    }
}
