package edu.wgu.d387_sample_code.internationalization;

import java.util.Locale;
import java.util.ResourceBundle;

public class WelcomeMsg implements Runnable {

    Locale locale;

    // Constructor
    public WelcomeMsg(Locale locale) {
        this.locale = locale;
    }

    // Loads the correct properties file based on locale
    public String getWelcomeMessage() {
        ResourceBundle bundle = ResourceBundle.getBundle("welcome",locale);
        return bundle.getString("welcome");
    }

    @Override
    // Implements Runnable so it can be run in a Thread
    public void run() {
        System.out.println( "Thread verification: " + getWelcomeMessage() + ", ThreadID: " + Thread.currentThread().getId() );
    }
}
