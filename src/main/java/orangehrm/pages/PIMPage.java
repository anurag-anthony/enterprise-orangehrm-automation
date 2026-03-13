package orangehrm.pages;

import java.time.Duration;

//import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PIMPage {
	WebDriver driver;
	
    @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[2]/a/span")
    private WebElement pimMenu;
    @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[1]/header/div[2]/nav/ul/li[3]/a")
    private WebElement addEmpButton;
    @FindBy(xpath = "//input[contains(@name,'firstName')]")
    private WebElement firstNameBox;
    @FindBy(xpath = "//input[contains(@name,'middleName')]")
    private WebElement middleNameBox;
    @FindBy(xpath = "//input[contains(@name,'lastName')]")
    private WebElement lastNameBox;
    @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div[2]/div[1]/div[2]/div/div/div[2]/input")
    private WebElement empIdBox;
    @FindBy(xpath = "//button[contains(@class,'oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space')]")
    private WebElement saveButton;
    @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[1]/a/span")
    private WebElement adminMenu;
    
    public PIMPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    
    public void addEmployee(String firstName,String middleName,String lastName,String i  ) throws InterruptedException {
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    	pimMenu.click();
    	wait.until(ExpectedConditions.elementToBeClickable(addEmpButton));
    	addEmpButton.click();
    	firstNameBox.sendKeys(firstName);
    	middleNameBox.sendKeys(middleName);
    	lastNameBox.sendKeys(lastName);
    	String empId = firstName+middleName+lastName+i;
    	empIdBox.sendKeys(Keys.CONTROL + "a");
    	empIdBox.sendKeys(empId);
    
    	wait.until(ExpectedConditions.elementToBeClickable(saveButton));
    	Thread.sleep(5000);
    	saveButton.click();
    	Thread.sleep(15000);
//    	wait.until(ExpectedConditions.invisibilityOfElementLocated(
//    	        By.className("oxd-form-loader")));
    	wait.until(ExpectedConditions.elementToBeClickable(saveButton));
    	saveButton.click();
    	Thread.sleep(5000);
    	
    }
}
