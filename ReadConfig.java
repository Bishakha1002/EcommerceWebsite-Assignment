package com.utility;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class ReadConfig {

    Properties pro;

    public ReadConfig() {
        try {
            File src = new File("./Configuration/config.properties");

            FileInputStream fis = new FileInputStream(src);

            pro = new Properties();
            pro.load(fis);

        } catch (Exception e) {
            System.out.println("Config file not found");
        }
    }

    public String getApplicationURL() {
        return pro.getProperty("url");
    }

    public String getBrowser() {
        return pro.getProperty("browser");
    }

    public String getUsername() {
        return pro.getProperty("username");
    }

    public String getPassword() {
        return pro.getProperty("password");
    }
}