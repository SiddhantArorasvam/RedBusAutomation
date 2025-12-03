import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Failed {
    
    public static String TakeScreenshot(WebDriver driver) throws IOException {
        
        String Time = new SimpleDateFormat("yyyyMMdd_HHmm").format(new Date());
        String FilePath = System.getProperty("user.dir")+"/automation/"+Time;
        
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        
        FileUtils.copyFile(src,new File(FilePath));
        
        return FilePath;
        
    }
}
