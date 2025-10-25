package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;

@SpringBootApplication
@RestController
public class DemoApplication {

    private static final List<String> QUOTES = List.of(
            "🚀 Keep coding, keep growing!",
            "☕ Java makes the world run smoother!",
            "🔥 Spring Boot is all about speed and simplicity!",
            "💡 Every bug teaches you something new!",
            "✨ Build. Test. Deploy. Repeat!"
    );

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @GetMapping("/")
    public String home() {
        String randomQuote = QUOTES.get(new Random().nextInt(QUOTES.size()));
        return "<html>" +
                "<head><title>Spring Boot Demo</title></head>" +
                "<body style='background-color:#0d1117;color:#00ff99;text-align:center;margin-top:100px;font-family:Segoe UI;'>" +
                "<h1 style='font-size:60px;'>🚀 Hello, Developer 👋</h1>" +
                "<h2 style='font-size:30px;color:#ffffff;'>Spring Boot is running successfully ✅</h2>" +
                "<p style='font-size:24px;color:#cccccc;'><b>🕒 Time:</b> " + LocalDateTime.now() + "</p>" +
                "<p style='font-size:24px;color:#cccccc;'><b>💬 Quote:</b> " + randomQuote + "</p>" +
                "</body></html>";
    }
}
