package com.example.demo;

import io.micrometer.tracing.annotation.SpanTag;
import io.micrometer.tracing.annotation.NewSpan;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    private static final Logger log = LoggerFactory.getLogger(HelloController.class);

    @GetMapping("/api/hello")
    public String hello() {
        log.info("Handling /api/hello request");
        return "Hello, Observability World!";
    }

    @GetMapping("/api/delay")
    @NewSpan("delayedOperation")
    public String delay() throws InterruptedException {
        log.info("Starting delayed operation...");
        Thread.sleep(1500); // Simulate work
        log.info("Finished delayed operation!");
        return "This response was delayed by 1.5 seconds.";
    }
}