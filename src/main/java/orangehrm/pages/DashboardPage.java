package orangehrm.pages;



import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;

public class DashboardPage {
	WebDriver driver;

   
    @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[2]/a/span")
    private WebElement pimMenu;

    @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[3]/a/span")
    private WebElement leaveMenu;

    @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[1]/aside/nav/div[2]/ul/li[1]/a")
    private WebElement adminMenu;


    @FindBy(css = ".orangehrm-dashboard-widget")
    private List<WebElement> dashboardWidgets;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    public int getWidgetCount() {
    
       return dashboardWidgets.size();
    }
    
  
    public void clickPIM() {
    	adminMenu.click();
        pimMenu.click();
    }

    public void clickLeave() {
        leaveMenu.click();
    }



}
