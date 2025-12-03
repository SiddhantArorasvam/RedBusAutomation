import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.SimpleTimeZone;

public class FailedScreenshotCopy {
    
    public static String TakeScreenshot(WebDriver driver) throws IOException {
        
        String timestamp = new SimpleDateFormat("YYYYMMDD HHmmss").format(new Date());
        String FilePath = System.getProperty("user.dir")+"/screenshotss/"+timestamp;
        
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        
        FileUtils.copyFile(src,new File(FilePath));
        
        return FilePath;
        
    }
}
