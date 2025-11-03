package com.biki.maildemo;

public class newmail {

    public static void main(String[] args) {
        try {
            // Call sendmail method and pass recipient email
            testsendmail.sendmail("ashutoshbiki786@gmail.com");
        } 
        
        catch (Exception e) 
        {
            System.out.println("Error occurred: " + e.getMessage());
            e.printStackTrace();
        }
    }
}
