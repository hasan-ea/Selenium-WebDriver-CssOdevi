package XpathTest.pagesX;

import CSSselectorTest.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

// Buttons sayfasındaki click işlemlerini yöneten Page sınıfı
public class PageClickButtonX extends BasePage {

    By buttonsMenu = By.xpath("//*[@id=\"item-4\"]");
    By clickMeBtn  = By.xpath("//button[text()='Click Me']");
    By resultText  = By.xpath("//*[@id=\"dynamicClickMessage\"]");

    public PageClickButtonX(WebDriver driver) {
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
