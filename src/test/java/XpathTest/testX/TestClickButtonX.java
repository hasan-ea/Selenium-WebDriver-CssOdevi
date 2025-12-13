package XpathTest.testX;


import CSSselectorTest.base.BaseTest;
import XpathTest.pagesX.PageClickButtonX;
import org.testng.Assert;
import org.testng.annotations.Test;

public class TestClickButtonX extends BaseTest {

    @Test
    public void testClickButton() {

        driver.get("https://demoqa.com/elements");

        PageClickButtonX page = new PageClickButtonX(driver);
        page.openButtons();
        page.scrollDown();
        page.waitSeconds(1);
        page.clickMeButton();

        Assert.assertEquals(
                page.getResultText(),
                "You have done a dynamic click"
        );
    }


}
