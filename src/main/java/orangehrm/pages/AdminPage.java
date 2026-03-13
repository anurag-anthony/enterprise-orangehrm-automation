package orangehrm.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AdminPage {
	WebDriver driver;
	
    @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[1]/a/span")
    private WebElement adminMenu;
    @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div[1]/button")
    private WebElement addUserButton;
    @FindBy(xpath = "(//div[contains(@class,'oxd-select-text-input')])[1]")
    private WebElement userRoleBox;
    @FindBy(xpath = "//input[contains(@placeholder,'Type for hints...')]")
    private WebElement empBox;
    @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div/div[3]/div/div[2]/div/div/div[2]/i")
    private WebElement statusBox;
    @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div/div[4]/div/div[2]/input")
    private WebElement userNameBox;
    @FindBy(xpath = "(//input[@type='password'])[1]")
    private WebElement passBox;
    @FindBy(xpath = "(//input[@type='password'])[2]")
    private WebElement conPassBox;
    
    @FindBy(xpath = "(//button[@type='submit'])")
    private WebElement saveButton;
    
    public AdminPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    
    public void dropDown(String value) {
    	
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    	String optionXpath = "//div[@role='listbox']//span[normalize-space()='" + value + "']";

		WebElement option = wait.until(
		ExpectedConditions.elementToBeClickable(By.xpath(optionXpath))
		);

		option.click();
    	
    }
    
    public void addUser(String userName,String password,String userRole,String emp,String empSelect,String status) throws InterruptedException {
    	adminMenu.click();
//    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
    	Thread.sleep(2000);
    	addUserButton.click();
    	userRoleBox.click();
    	
    	
    	
    	dropDown(userRole);
    	
//    	String optionXpath = "//div[@role='listbox']//span[normalize-space()='" + userRole + "']";
//
//		WebElement option = wait.until(
//		ExpectedConditions.elementToBeClickable(By.xpath(optionXpath))
//		);
//
//		option.click();
		Thread.sleep(2000);
		userRoleBox.click();
		empBox.sendKeys(emp);
		Thread.sleep(2000);
		dropDown(empSelect);
//    	String optionXpath2 = "//div[@role='listbox']//span[normalize-space()='" + empSelect + "']";
//
//		WebElement option2 = wait.until(
//		ExpectedConditions.elementToBeClickable(By.xpath(optionXpath2))
//		);
//
//		option2.click();
    	Thread.sleep(2000);
    	
    	statusBox.click();
    	
    	dropDown(status);
//    	String optionXpath1 = "//div[@role='listbox']//span[normalize-space()='" + status + "']";
//
//		WebElement option1 = wait.until(
//		ExpectedConditions.elementToBeClickable(By.xpath(optionXpath1))
//		);
//
//		option1.click();
		userNameBox.sendKeys(userName);
		passBox.sendKeys(password);
    	conPassBox.sendKeys(password);
    	Thread.sleep(2000);
    	saveButton.click();
    	
    }


}

