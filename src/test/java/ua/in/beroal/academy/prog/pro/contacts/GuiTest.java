package ua.in.beroal.academy.prog.pro.contacts;

import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;
import java.util.List;
import java.util.function.Supplier;
import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class GuiTest {

    private static final String HOSTNAME = "http://127.0.0.1";
    private static final String CONTACT_LIST_TBODY_XPATH = "//table[@id='contact-lists-table']/tbody";
    private static final By CONTACT_LISTS_TR_LOCATOR = By.xpath(CONTACT_LIST_TBODY_XPATH + "/*");
    private static final By FORM_SAVE_LOCATOR = By.xpath(String.format(".//*[text()='%c']", 0x1F4BE));
    private static final By FORM_CANCEL_LOCATOR = By.xpath(String.format(".//*[text()='%c']", 0x1F4A8));
    private static final By DELETE_LOCATOR = By.xpath(String.format(".//*[text()='%c']", 0x274C));
    private static final By GO_TO_CONTACTS_LOCATOR = By.xpath(String.format(".//*[text()='%c']", 0x1F464));
    private static final By START_INSERT_LOCATOR = By.xpath(String.format(".//*[text()='%c']", 0x1F195));

    @LocalServerPort
    private int port;

    private WebDriver webDriver;
    private WebDriverWait webDriverWait;

    @BeforeEach
    public void setUp() throws Exception {
        webDriver = WebDriverManager.firefoxdriver().create();
        webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2));

        webDriverWait = new WebDriverWait(webDriver, Duration.ofSeconds(2));

        getHomePage();
        webDriver.findElement(By.id("clear")).click();
        webDriverWait.until(ExpectedConditions.alertIsPresent());
        webDriver.switchTo().alert().accept();
        refreshContactLists();
        webDriverWait.until(ExpectedConditions.numberOfElementsToBe(CONTACT_LISTS_TR_LOCATOR, 0));
    }

    private void refreshContactLists() {
        webDriver.findElement(By.id("refresh")).click();
        sleepReq();
    }

    @AfterEach
    public void tearDown() throws Exception {
        webDriver.quit();
    }

    private String homeUrl() {
        return String.format("%s:%d", HOSTNAME, port);
    }

    private void getHomePage() {
        final String homeUrl = homeUrl();
        webDriver.get(homeUrl);
    }

    private void sleep(final int millis) {
        try {
            Thread.sleep(millis);
        } catch (InterruptedException ex) {
        }
    }

    private void sleepReq() {
        sleep(500);
    }

    private int contactListN() {
        return webDriver.findElements(CONTACT_LISTS_TR_LOCATOR).size();
    }

    private static WebElement findGoToContacts(WebElement form) {
        return form.findElement(GO_TO_CONTACTS_LOCATOR);
    }

    private static WebElement findDelete(WebElement form) {
        return form.findElement(DELETE_LOCATOR);
    }

    private static WebElement findFormSave(WebElement form) {
        return form.findElement(FORM_SAVE_LOCATOR);
    }

    private static WebElement findFormCancel(WebElement form) {
        return form.findElement(FORM_CANCEL_LOCATOR);
    }

    private WebElement findStartInsert() {
        return webDriver.findElement(START_INSERT_LOCATOR);
    }

    private WebElement findInsertForm() {
        return webDriver.findElement(By.id("insert-form"));
    }

    private static WebElement findInsertFormTitleInput(WebElement insertForm) {
        return insertForm.findElement(By.xpath(".//input[@type='text'][@id='insert-form-title']"));
    }

    private static WebElement findStartUpdate(WebElement row) {
        return row.findElement(By.xpath("./td//*[contains(@class, 'start-update')]"));
    }

    private static WebElement findUpdateFormTitleInput(WebElement updateForm) {
        return updateForm.findElement(By.xpath(".//input[@type='text'][@id='update-form-title']"));
    }

    private void insert(final String title) {
        findStartInsert().click();
        WebElement insertForm = findInsertForm();
        findInsertFormTitleInput(insertForm).sendKeys(title);
        findFormSave(insertForm).click();
        sleepReq();
    }

    @Test
    public void testInsertCancel() {
        assertEquals(0, contactListN());
        findStartInsert().click();
        WebElement insertForm = findInsertForm();
        final String title = "chu222*()\\ /=+@/.,:*!#$&rch";
        findInsertFormTitleInput(insertForm).sendKeys(title);
        findFormCancel(insertForm).click();
        assertEquals(0, contactListN());
    }

    @Test
    public void testInsertSave() {
        final String title = "chu222*()\\ /=+@/.,:*!#$&rch";

        assertEquals(0, contactListN());
        insert(title);

        assertEquals(1, contactListN());
        Supplier<Boolean> equalsTitle = () -> webDriver.findElements(CONTACT_LISTS_TR_LOCATOR)
                .get(0)
                .findElement(By.xpath("(./td)[1]"))
                .getText()
                .equals(title);
        assertTrue(equalsTitle.get());
        refreshContactLists();
        assertEquals(1, contactListN());
        assertTrue(equalsTitle.get());
    }

    /**
     * Start updating a row; cancel.
     *
     * There is a bug in the web GUI which transforms a non-empty sequence of spaces into one space when you cancel
     * updating a row.
     */
    @Test
    public void testUpdateCancel() {
        final String title = "ch `i8hf0 e'..s./ uw4yhdsj2*()\\\\ /=j,:*!#$&rch";
        final String titleAddition = "animals";

        assertEquals(0, contactListN());
        insert(title);

        assertEquals(1, contactListN());
        WebElement tbody = webDriver.findElement(By.xpath(CONTACT_LIST_TBODY_XPATH));
        final WebElement row = tbody.findElements(By.xpath("./*")).get(0);
        findStartUpdate(row).click();
        final WebElement inputElement = findUpdateFormTitleInput(tbody);
        inputElement.sendKeys(titleAddition);
        findFormCancel(tbody).click();

        assertEquals(1, contactListN());
        Supplier<Boolean> equalsTitle = () -> webDriver.findElements(CONTACT_LISTS_TR_LOCATOR)
                .get(0)
                .findElement(By.xpath("(./td)[1]"))
                .getText()
                .equals(title);
        assertTrue(equalsTitle.get());
    }

    @Test
    public void testUpdateSave() {
        final String title0 = "ch `i8hf0 e'..s./ uw4yhdsj2*()\\ /=j,:*!#$&rch";
        final String title1 = "animals";

        assertEquals(0, contactListN());
        insert(title0);

        assertEquals(1, contactListN());
        WebElement tbody = webDriver.findElement(By.xpath(CONTACT_LIST_TBODY_XPATH));
        final WebElement row = tbody.findElements(By.xpath("./*")).get(0);
        findStartUpdate(row).click();
        final WebElement inputElement = findUpdateFormTitleInput(tbody);
        inputElement.clear();
        inputElement.sendKeys(title1);
        findFormSave(tbody).click();

        assertEquals(1, contactListN());
        Supplier<Boolean> equalsTitle = () -> webDriver.findElements(CONTACT_LISTS_TR_LOCATOR)
                .get(0)
                .findElement(By.xpath("(./td)[1]"))
                .getText()
                .equals(title1);
        assertTrue(equalsTitle.get());
        refreshContactLists();
        assertEquals(1, contactListN());
        assertTrue(equalsTitle.get());
    }

    @Test
    public void testDelete() {
        assertEquals(0, contactListN());
        insert("ch `i8hf0 e'..s./ uw4yhdsj2*()\\ /=j,:*!#$&rch");
        insert("animals");
        insert("robots");

        assertEquals(3, contactListN());
        WebElement tbody = webDriver.findElement(By.xpath(CONTACT_LIST_TBODY_XPATH));
        final WebElement row = tbody.findElement(By.xpath("(./*)[1]"));
        findStartUpdate(row).click();
        findDelete(tbody).click();

        assertEquals(2, contactListN());
        refreshContactLists();
        assertEquals(2, contactListN());
    }

    private void goToContactSearch() {
        webDriver.findElement(By.id("go-to-contact-search")).click();
    }

    private WebElement findContactSearchText() {
        return webDriver.findElement(By.id("contact-search-text"));
    }

    @Test
    public void testGoToContactSearch() {
        goToContactSearch();
        findContactSearchText();
    }

    @Test
    public void testGoToContactLists() {
        goToContactSearch();
        webDriver.findElement(By.id("go-to-contact-lists")).click();
        webDriver.findElement(By.xpath(CONTACT_LIST_TBODY_XPATH));
    }

    private void goToContacts() {
        final String title = "barbarians";

        assertEquals(0, contactListN());
        insert(title);
        WebElement tbody = webDriver.findElement(By.xpath(CONTACT_LIST_TBODY_XPATH));
        final WebElement row = tbody.findElement(By.xpath("(./*)[1]"));
        findGoToContacts(row).click();
        WebElement titleElement = webDriver.findElement(By.cssSelector(".contact-list-title"));
        assertEquals(title, titleElement.getText());
    }

    @Test
    public void testGoToContacts() {
        goToContacts();
    }

    private void insertContact(String name, long phone, String email) {
        findStartInsert().click();
        WebElement insertForm = findInsertForm();
        List<WebElement> inputElements = insertForm.findElements(By.xpath(".//input[@type='text']"));
        inputElements.get(0).sendKeys(name);
        WebElement phoneElement = inputElements.get(1);
        phoneElement.clear();
        phoneElement.sendKeys(Long.toString(phone));
        inputElements.get(2).sendKeys(email);
        findFormSave(insertForm).click();
        sleepReq();
    }

    private void insertTestContacts() {
        insertContact("Sam", 372910378, "sam@oracle.com");
        insertContact("Sean", 172965778, "sss@oracle.com");
        insertContact("Pam", 493891378, "pam@oracle.com");
    }

    private WebElement findContactSearchResultsTbody() {
        return webDriver.findElement(By.xpath("//table[@id='contact-search-results-table']/tbody"));
    }

    private void search(String needle, int searchResultN) {
        goToContacts();
        insertTestContacts();
        goToContactSearch();
        WebElement needleElement = findContactSearchText();
        needleElement.sendKeys(needle);
        sleepReq();
        assertEquals(searchResultN, findContactSearchResultsTbody().findElements(By.xpath("./*")).size());
    }

    @Test
    public void testSearchAll() {
        search("%", 3);
    }

    @Test
    public void testSearchS() {
        search("S%", 2);
    }
}
