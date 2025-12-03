import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;
import java.io.IOException;
import java.security.Timestamp;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FailedScreeshot {
    
    public static String TakeScreenshot(WebDriver driver) throws IOException {
        
        String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        String FilePath = System.getProperty("user.dir"+"/screenshots/"+timestamp);
        
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        
        FileUtils.copyFile(src,new File(FilePath));
      
        return FilePath;
   
    }
    
    
  
    
}
