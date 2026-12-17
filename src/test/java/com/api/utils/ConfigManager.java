
package com.api.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigManager {

    public static String getProperty(String key) throws IOException {

        Properties prop = new Properties();

        String filePath = System.getProperty("user.dir")
                + "/src/main/resources/Config/config.properties";

        FileInputStream fileInputStream = new FileInputStream(filePath);

        prop.load(fileInputStream);

        fileInputStream.close();

        return prop.getProperty(key);
    }
}
