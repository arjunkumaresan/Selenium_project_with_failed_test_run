package Utilities;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

public Properties initializeproperties()
{
    Properties prop = new Properties();
    File fileprop = new File(System.getProperty("user.dir")+"\\src\\test\\resources\\Config.properties");

    try{
        FileInputStream fis=new FileInputStream(fileprop);
        prop.load(fis);
    }
    catch (Throwable e)
    {
        e.printStackTrace();
    }
    return prop;
}

}
