package edu.wgu.d387_sample_code.translations;

import java.util.Locale;
import java.util.ResourceBundle;

public class DisplayWelcome implements Runnable {
    Locale locale;

    public DisplayWelcome(Locale locale) {
        this.locale = locale;
    }
    public String getWelcomeMessage() {
        ResourceBundle resourceBundle = ResourceBundle.getBundle("welcome", locale);
        return resourceBundle.getString("welcomeMessage");
    }

    @Override
    public void run() {}
}
