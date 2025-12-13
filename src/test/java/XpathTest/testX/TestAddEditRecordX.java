package XpathTest.testX;

import CSSselectorTest.base.BaseTest;
import CSSselectorTest.enums.Field;
import XpathTest.pagesX.PageAddRecordX;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.util.HashMap;
import java.util.Map;

public class TestAddEditRecordX extends BaseTest {

    @Test
    public void testAddAndEditRecord() {

        driver.get("https://demoqa.com/webtables");

        PageAddRecordX page = new PageAddRecordX(driver);

        // KAYIT EKLEME
        page.clickAddButton();
        page.addNewRecord(
                "Ali",
                "Yılmaz",
                "ali@test.com",
                "30",
                "10000",
                "IT"
        );

        // KAYIT GÜNCELLEME (isim + yaş)
        page.clickEditRecord4();

        Map<Field, String> update = new HashMap<>();
        update.put(Field.FIRST_NAME, "Alix");
        update.put(Field.AGE, "15");

        page.editRecord(update);

        // DOĞRULAMA
        Assert.assertTrue(driver.getPageSource().contains("Alix"));
        Assert.assertTrue(driver.getPageSource().contains("15"));
    }
}
