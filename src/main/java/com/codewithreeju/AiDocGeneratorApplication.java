package com.codewithreeju;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;

@SpringBootApplication
public class AiDocGeneratorApplication {

    private static final Logger log = LoggerFactory.getLogger(AiDocGeneratorApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(AiDocGeneratorApplication.class, args);
    }

    @EventListener(ApplicationReadyEvent.class)
    public void onApplicationReady() {
        log.info("AI Documentor Application started successfully");
        log.info("Health check available at: http://localhost:8080/actuator/health");
        log.info("Swagger UI available at: http://localhost:8080/swagger-ui.html");
    }

}
