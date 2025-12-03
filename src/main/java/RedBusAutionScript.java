import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class RedBusAutionScript {
    
    public static void main(String[] args) throws InterruptedException {
        
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        WebDriver wd = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(wd, Duration.ofSeconds(20));
        wd.get("https://www.redbus.in/");
        
        
        By FromFieldLocator = By.xpath("//div[contains(@class,\"srcDestWrapper\") and @role=\"button\"][1]");
        By FromFieldSuggestionLocator = By.xpath("//div[@aria-label ='Search suggestions']");
        By FromFieldSearchCategoriesLocator = By.xpath("//div[contains(@class,'searchCategory')]");
        
        WebElement FormFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(FromFieldLocator));
        FormFieldElement.click();
        WebElement FormFieldSuggestionElement = wait.until(ExpectedConditions.visibilityOfElementLocated(FromFieldSuggestionLocator));
        
        WebElement Searchelement = wd.switchTo().activeElement();
        Searchelement.sendKeys("Mumbai");
        
        List<WebElement> searchlist = wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(FromFieldSearchCategoriesLocator,2));
        System.out.println(searchlist.size());
        
        WebElement SpecificSectionElement = searchlist.get(0);
        By SpecificSelectionLocator = By.xpath(".//div[contains(@class,'listHeader')]");
        List<WebElement> FromResultCount = SpecificSectionElement.findElements(SpecificSelectionLocator);
        
        //System.out.println(FromResultCount.size());
        
        for (WebElement ListText :FromResultCount){
            
          //  System.out.println();
            
            if (ListText.getText().equalsIgnoreCase("Mumbai")){
            
                ListText.click();
                break;
            }
            
        }
        
        //------------- To Handling
        
        WebElement ToSearchelement = wd.switchTo().activeElement();
        ToSearchelement.sendKeys("Pune");
        
        By ToFieldSearchCategoriesLocator = By.xpath("//div[contains(@class,\"searchCategory\")]");
        
        List<WebElement> Tosearchlist = wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(ToFieldSearchCategoriesLocator,2));
        System.out.println(Tosearchlist.size());
        
        WebElement ToSectionElement = Tosearchlist.get(0);
        By ToSelectionLocator = By.xpath(".//div[contains(@class,'listHeader')]");
        List<WebElement> ToResultCount = ToSectionElement.findElements(ToSelectionLocator);
        
        System.out.println(ToResultCount.size());
        for (WebElement ToLocation :ToResultCount){
            
            if (ToLocation.getText().equalsIgnoreCase("Pune")){
                
                ToLocation.click();
                break;
            }
        }
    }
}
