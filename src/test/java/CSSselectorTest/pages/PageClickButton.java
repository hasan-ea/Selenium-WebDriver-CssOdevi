package CSSselectorTest.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

// Buttons sayfasındaki click işlemlerini yöneten Page sınıfı
public class PageClickButton extends BasePage {

    By buttonsMenu = By.cssSelector("li#item-4");
    By clickMeBtn  = By.cssSelector("button.btn-primary:not(#doubleClickBtn):not(#rightClickBtn)");
    By resultText  = By.cssSelector("#dynamicClickMessage");

    public PageClickButton(WebDriver driver) {
        super(driver);
    }

    // Buttons menüsünü açar
    public void openButtons() {
        click(buttonsMenu);
    }

    // "Click Me" butonuna tıklar
    public void clickMeButton() {
        click(clickMeBtn);
    }

    // Tıklama sonrası ekranda görünen mesajı döndürür
    public String getResultText() {
        return getText(resultText);
    }
}
