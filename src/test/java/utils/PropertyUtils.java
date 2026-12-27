package utils;

import java.io.FileInputStream;
import java.util.Properties;

public class PropertyUtils {


    public String readProperty(String filePath, String propertyName) throws Exception {
        Properties pr = new Properties();
        FileInputStream fis = new FileInputStream(filePath);
        pr.load(fis);

        return pr.getProperty(propertyName);


    }

}
