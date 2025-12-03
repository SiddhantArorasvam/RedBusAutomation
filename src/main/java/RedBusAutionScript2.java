import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class RedBusAutionScript2 {
    
    public static void main(String[] args) {
        
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        WebDriver wd = new ChromeDriver(options);
        WebDriverWait wait = new WebDriverWait(wd, Duration.ofSeconds(10));
        wd.get("https://www.redbus.in/");
        
        
        By FromFieldLocator = By.xpath("//div[contains(@class,\"srcDestWrapper\") and @role=\"button\"][1]");
        By FromFieldSuggestionLocator = By.xpath("//div[@aria-label ='Search suggestions']");
        By FromFieldSearchCategoriesLocator = By.xpath("//div[contains(@class,'searchCategory')]");
        
        WebElement FormFieldElement = wait.until(ExpectedConditions.visibilityOfElementLocated(FromFieldLocator));
        FormFieldElement.click();
        WebElement FormFieldSuggestionElement = wait.until(ExpectedConditions.visibilityOfElementLocated(FromFieldSuggestionLocator));
        
        
        LocationSelector(wd, wait,"Mumbai");
        LocationSelector(wd, wait,"Pune");
        
        By SearchButtonLocator = By.xpath("//button[contains(@class,\"searchButtonWrapper\")]");
        WebElement SearchButtonElement = wait.until(ExpectedConditions.elementToBeClickable(SearchButtonLocator));
        SearchButtonElement.click();
        
        By PrimoButtonLocator = By.xpath("//div[contains(text(),\"Primo\")]");
        WebElement PrimoButtonElement = wait.until(ExpectedConditions.elementToBeClickable(PrimoButtonLocator));
        PrimoButtonElement.click();
        
        By tupplewrapperlocator = By.xpath("//li[contains(@class,\"tupleWrapper\")]");
        By BusesNameLocator = By.xpath(".//div[contains(@class,\"travelsName\")]");
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(tupplewrapperlocator));
        
        
        By SleeperButtonLocator = By.xpath("//div[contains(text(),\"SLEEPER\")]");
        WebElement SleeperButtonElement = wait.until(ExpectedConditions.elementToBeClickable(SleeperButtonLocator));
        SleeperButtonElement.click();
        
       
        
        By BusesNumberLocator = By.xpath("//span[contains(@class,\"subtitle\")]");
        
        
        if(wait.until(ExpectedConditions.textToBePresentInElementLocated(BusesNumberLocator,"buses"))){
            
            WebElement BusesNumber = wait.until(ExpectedConditions.elementToBeClickable(BusesNumberLocator));
            System.out.println(BusesNumber.getText());
        }

        
        
        
        JavascriptExecutor js = (JavascriptExecutor) wd;
        
        
        
        
        while (true){
            
            List<WebElement> rowList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(tupplewrapperlocator));
            List<WebElement> EOList = wd.findElements(By.xpath("//span[contains(text(),\"End of list\")]"));
            
            if (!EOList.isEmpty()){
                
                break;
            }
            js.executeScript("arguments[0].scrollIntoView({behaviour :'smooth'})",rowList.get(rowList.size()-3));
            
        }
        List<WebElement> rowList = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(tupplewrapperlocator));
        for(WebElement rows : rowList){
        
          String BusesName =   rows.findElement(BusesNameLocator).getText();
            System.out.println(BusesName);
        
        }
        
        System.out.println("Total Number of buses Printed are "+rowList.size());
        
    }
    
    private static void LocationSelector(WebDriver wd, WebDriverWait wait, String Location) {
        WebElement ToSearchelement = wd.switchTo().activeElement();
        ToSearchelement.sendKeys(Location);
        
        By ToFieldSearchCategoriesLocator = By.xpath("//div[contains(@class,\"searchCategory\")]");
        
        List<WebElement> Tosearchlist = wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(ToFieldSearchCategoriesLocator,2));
        System.out.println(Tosearchlist.size());
        
        WebElement ToSectionElement = Tosearchlist.get(0);
        By ToSelectionLocator = By.xpath(".//div[contains(@class,'listHeader')]");
        List<WebElement> ToResultCount = ToSectionElement.findElements(ToSelectionLocator);
        
        System.out.println(ToResultCount.size());
        for (WebElement ToLocation :ToResultCount){
            
            if (ToLocation.getText().equalsIgnoreCase(Location)){
                
                ToLocation.click();
                break;
            }
        }
    }
}
