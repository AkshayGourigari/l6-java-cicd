package com.example;

import com.sun.net.httpserver.HttpServer;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class App {

    public static void main(String[] args) throws Exception {

        MessageService service = new MessageService();

        HttpServer server = HttpServer.create(
            new InetSocketAddress("0.0.0.0", 8081), 0
        );

        server.createContext("/", exchange -> {

            String response = service.getMessage();

            byte[] body = response.getBytes(StandardCharsets.UTF_8);

            exchange.getResponseHeaders()
                    .set("Content-Type", "text/plain");

            exchange.sendResponseHeaders(200, body.length);

            try (var output = exchange.getResponseBody()) {
                output.write(body);
            }
        });

        server.createContext("/health", exchange -> {

            byte[] body = "OK".getBytes(StandardCharsets.UTF_8);

            exchange.sendResponseHeaders(200, body.length);

            try (var output = exchange.getResponseBody()) {
                output.write(body);
            }
        });

        server.start();

        System.out.println("Application started on port 8081");
    }
}
