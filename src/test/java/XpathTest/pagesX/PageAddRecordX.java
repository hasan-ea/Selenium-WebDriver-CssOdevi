package XpathTest.pagesX;

import CSSselectorTest.enums.Field;
import CSSselectorTest.pages.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.util.Map;

/**
 * Kayıt ekleme ve düzenleme işlemleri için Page sınıfı.
 */
public class PageAddRecordX extends BasePage {

    // ===== CSS SELECTOR'LER =====

    private final By ButtonAdd = By.xpath("//button[@id='addNewRecordButton']");
    private final By BoxFirstName = By.xpath("//input[@id='firstName']");
    private final By BoxLastName = By.xpath("//input[@id='lastName']");
    private final By BoxEmail = By.xpath("//input[@id='userEmail']");
    private final By BoxAge = By.xpath("//input[@id='age']");
    private final By BoxSalary = By.xpath("//input[@id='salary']");
    private final By BoxDepartment = By.xpath("//input[@id='department']");
    private final By ButtonSubmit = By.xpath("//button[@id='submit']");
    private final By ButtonEditRecord4 = By.xpath("//span[@id='edit-record-4']//*[name()='svg']//*[name()='path' and contains(@d,'M880 836H1')]");

    public PageAddRecordX(WebDriver driver) {
        super(driver);
    }

    /* ================= ADD ================= */

    // Add butonuna tıklar
    public void clickAddButton() {
        click(ButtonAdd);
    }

    // Yeni kayıt ekleme işlemi
    public void addNewRecord(String firstName,
                             String lastName,
                             String email,
                             String age,
                             String salary,
                             String department) {

        type(BoxFirstName, firstName);
        type(BoxLastName, lastName);
        type(BoxEmail, email);
        type(BoxAge, age);
        type(BoxSalary, salary);
        type(BoxDepartment, department);

        click(ButtonSubmit);
    }

    /* ================= Edit Button ================= */

    // Son eklenen kaydın edit butonuna tıklar
    public void clickEditRecord4() {
        waitSeconds(1);
        scrollDown();
        waitSeconds(1);
        click(ButtonEditRecord4);
    }

    /* ================= Esnek Edit ================= */

    // Gönderilen alanlara göre kayıt günceller
    public void editRecord(Map<Field, String> updates) {

        for (Map.Entry<Field, String> entry : updates.entrySet()) {

            Field field = entry.getKey();
            String value = entry.getValue();

            clearAndType(getLocator(field), value);
        }

        click(ButtonSubmit);
    }


    /* ================= LOCATOR MAP ================= */

    // Field enum değerine göre ilgili input alanını döndürür
    private By getLocator(Field field) {
        switch (field) {
            case FIRST_NAME: return BoxFirstName;
            case LAST_NAME: return BoxLastName;
            case EMAIL: return BoxEmail;
            case AGE: return BoxAge;
            case SALARY: return BoxSalary;
            case DEPARTMENT: return BoxDepartment;
            default:
                throw new IllegalArgumentException("Desteklenmeyen alan: " + field);
        }
    }
}
