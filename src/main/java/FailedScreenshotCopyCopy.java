import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FailedScreenshotCopyCopy {

    public static String TakeScreenshot(WebDriver driver) throws IOException {
        
        String time = new SimpleDateFormat("YYYYMMDD HHmm").format(new Date());
        String Filepath = System.getProperty("user.dir"+"/timestamp/"+time);
        
        File src = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
        
        FileUtils.copyFile(src,new File(Filepath));
        
        return Filepath;
        
    }
}
