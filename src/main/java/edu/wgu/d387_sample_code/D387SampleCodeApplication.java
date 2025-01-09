package edu.wgu.d387_sample_code;

import edu.wgu.d387_sample_code.translations.DisplayWelcome;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Locale;

@SpringBootApplication
public class D387SampleCodeApplication {
	public static void main(String[] args) {
		SpringApplication.run(D387SampleCodeApplication.class, args);

		DisplayWelcome displayWelcomeEnglish = new DisplayWelcome(Locale.US);
		Thread englishMessage = new Thread(displayWelcomeEnglish);
		englishMessage.start();

		DisplayWelcome displayWelcomeFrench = new DisplayWelcome(Locale.CANADA_FRENCH);
		Thread frenchMessage = new Thread(displayWelcomeFrench);
		frenchMessage.start();
	}
}
