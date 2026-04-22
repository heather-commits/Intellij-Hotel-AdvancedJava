package edu.wgu.d387_sample_code.internationalization;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Locale;

// Allow Angular frontend on port 4200 to make requests to this controller
@CrossOrigin(origins = "http://localhost:4200")
// Marks this class as a REST API controller — all methods return data directly (not a view)
@RestController
public class WelcomeController {

    /**
     * Handles GET requests to /welcome
     * Accepts a language tag as a URL parameter and returns the
     * corresponding welcome message from the properties files.
     *
     * Example call: GET http://localhost:8080/welcome?lang=en-US
     *
     * @param lang  the language tag from the URL (e.g. "en-US", "fr-CA")
     * @return      the localized welcome message with HTTP 200 OK status
     */
    @GetMapping("/welcome")
    public ResponseEntity<String> displayWelcome (@RequestParam("lang") String lang) { // Request the html lang parameter here
        // Convert the lang string (e.g. "en-US") into a Java Locale object
        Locale locale = Locale.forLanguageTag(lang);
        // Create a WelcomeMsg instance using the locale to look up the correct properties file
        WelcomeMsg welcomeMessage = new WelcomeMsg(locale);
        // Return the localized message with a 200 OK HTTP status back to the caller
        return new ResponseEntity<String> (welcomeMessage.getWelcomeMessage(), HttpStatus.OK);
    }
}
