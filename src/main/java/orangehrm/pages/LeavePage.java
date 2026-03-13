package orangehrm.pages;

import java.time.Duration;


import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LeavePage {
	WebDriver driver;
	
	@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[1]/header/div[2]/nav/ul/li[1]/a")
	private WebElement applyButton;
	
	@FindBy(xpath = "//p[contains(text(),'No Leave Types')]")
	private java.util.List<WebElement> leaveBalanceMessage;
	
	@FindBy(xpath = "//li[contains(@class,'oxd-topbar-body-nav-tab') and contains(@class,'--parent')]")
	WebElement entitleButton;
	

	@FindBy(xpath = "//a[normalize-space()='Add Entitlements']")
	WebElement addEntitleButton;;
    
    @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div/div/div/div[2]/div[2]/div[2]/div/label")
    private WebElement empSelectButtot;	
    
    @FindBy(xpath = "//label[text()='Leave Type']/following::div[contains(@class,'oxd-select-text-input')][1]")
    private WebElement leaveTypeDropdown;
	
    @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[3]/div/div[3]/div/div[2]/input")
	private WebElement entitlement;
	
    @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[4]/button[2]")
	private WebElement saveButton;
    
    @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[2]/div/div/div/div[4]/div/button[2]")
    private WebElement confirmButton;
	
    @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[1]/div/div[1]/div/div[2]/div/div/div[1]")
	private WebElement leaveDropdown;	
	
    @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[2]/div/div[1]/div/div[2]/div/div/input")
	private WebElement fromDateInputBox;
	
    @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[2]/div/div[2]/div/div[2]/div/div/input")
	private WebElement toDateInputBox;
	
    @FindBy(xpath="//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div/form/div[5]/button")
	private WebElement applySubmitButton;
	
	
	

    public LeavePage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    public void addEntitlement(String leaveTypeName,String setLeaveBalance) throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
		Actions actions = new Actions(driver);

		actions.moveToElement(entitleButton).perform();
    	wait.until(ExpectedConditions.elementToBeClickable(entitleButton));
    	entitleButton.click();

    	wait.until(ExpectedConditions.elementToBeClickable(addEntitleButton));
    	addEntitleButton.click();
    	empSelectButtot.click();
		leaveTypeDropdown.click();


		String optionXpath = "//div[@role='listbox']//div[contains(@class,'oxd-select-option')]//span[normalize-space()='" + leaveTypeName + "']";

		WebElement option = wait.until(
		ExpectedConditions.elementToBeClickable(By.xpath(optionXpath))
		);

		option.click();
	    entitlement.sendKeys(setLeaveBalance);
	    Thread.sleep(2000);
	    saveButton.click();
	    Thread.sleep(2000);
	    confirmButton.click();
	    Thread.sleep(2000);
    }
    public void applyLeave(String leaveTypeName,String fromDate,String toDate,String setLeaveBalance) throws InterruptedException {
    	applyButton.click();
    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(2));
//    	if (leaveBalanceMessage.size() > 0)  {
    		addEntitlement(leaveTypeName,setLeaveBalance);
    		wait.until(ExpectedConditions.elementToBeClickable(applyButton));
    		applyButton.click();
    		Thread.sleep(2000);
    		leaveDropdown.click();
    		Thread.sleep(2000);
//    	}
    	

    	String optionXpath = "//div[@role='listbox']//div[normalize-space()='" + leaveTypeName + "']";

    	WebElement option = wait.until(
    	        ExpectedConditions.elementToBeClickable(By.xpath(optionXpath))
    	);

    	option.click();
    	Thread.sleep(2000);
    	fromDateInputBox.sendKeys(fromDate);
    	
//    	firstNameInput.sendKeys(Keys.DELETE);
    	toDateInputBox.sendKeys(Keys.CONTROL + "a");
    	toDateInputBox.sendKeys(toDate);
    	Thread.sleep(2000);
    	applySubmitButton.click();
    	Thread.sleep(2000);
    	

    }
    

}
