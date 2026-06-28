# 🚀 Linking Logs to Traces: The Ultimate Spring Boot, Loki, and Tempo Guide

Have you ever stared at an error log in Grafana Loki, seen a cryptic ID, and then had to manually copy-paste it into your tracing tool just to see what happened? 

It’s time to stop doing that. 

In this guide, we’ll build a fully automated observability pipeline using **Spring Boot**, **Grafana Loki**, and **Grafana Tempo**. We will configure the system so that when you look at a log in Loki, a clickable button instantly takes you to the exact distributed trace in Tempo. Let's dive in!

## 🏗️ The Architecture

Our ecosystem consists of 5 Dockerized components:
1. **Spring Boot App**: A Java 21 REST API generating traffic.
2. **Grafana Tempo**: Receives traces via OpenTelemetry (OTLP).
3. **Grafana Loki**: Stores our application logs.
4. **Promtail**: Reads the Spring Boot log file, extracts the `traceId`, and ships it to Loki.
5. **Grafana**: The UI that acts as the "glue" connecting logs to traces.

## 🪄 The "Secret Sauce": How the Linking Works

Grafana doesn't magically know that a log belongs to a trace. We have to build the bridge. Here is the lifecycle of a request:

1. **Generation**: Spring Boot uses Micrometer Tracing to generate a `traceId` for every incoming HTTP request.
2. **Injection**: We configure `logback-spring.xml` to inject this `traceId` into the MDC (Mapped Diagnostic Context), printing it in plain text: `traceId=8f3a2b...`.
3. **Extraction**: Promtail reads the log file. We use a **Regex Pipeline Stage** to extract that exact `traceId` and attach it as a metadata label to the log in Loki.
4. **Visualization**: In Grafana, we configure **Derived Fields** on the Loki Data Source. Grafana scans the log line, finds the `traceId`, and dynamically renders a button that queries Tempo for that exact ID.

## 🛠️ How to Run It

1. Clone the repository.
2. Ensure you have Docker and Docker Compose installed.
3. Run the magic command:
   ```bash
   docker-compose up --build
4. Hit the GET http://localhost:8080/api/hello using curl/postman/web-browser.
5. Open your browser and navigate to http://localhost:3000/explore to open Grafana UI.
6. Make sure that 'Loki' is selected as datasource (besides the 'Outline` button).
7. From 'Select label' drop-down pick 'job', and then from 'Select value' drop-down pick 'spring-boot-app'
8. Press the blue 'Run query' button at the upper-right corner.
9. Click on any row with `traceId=...` to see the details of that log, and click the blue 'Tempo' button.
10. Congrats! 🎉 Now you've found the trace for that log.