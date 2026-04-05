package com.retail.automation.utils;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.concurrent.Executors;

public final class LocalAppServer {

    private static HttpServer server;
    private static final int PORT = 8085;

    private LocalAppServer() {
    }

    public static synchronized void start() {
        if (server != null) {
            return;
        }
        try {
            server = HttpServer.create(new InetSocketAddress(PORT), 0);
            server.createContext("/", exchange -> serve(exchange, "/site/index.html", "text/html"));
            server.createContext("/products", exchange -> serve(exchange, "/site/products.html", "text/html"));
            server.createContext("/product_details/1", exchange -> serve(exchange, "/site/product-1.html", "text/html"));
            server.createContext("/view_cart", exchange -> serve(exchange, "/site/cart.html", "text/html"));
            server.createContext("/styles.css", exchange -> serve(exchange, "/site/styles.css", "text/css"));
            server.createContext("/app.js", exchange -> serve(exchange, "/site/app.js", "application/javascript"));
            server.setExecutor(Executors.newCachedThreadPool());
            server.start();
        } catch (IOException e) {
            throw new IllegalStateException("Unable to start local application server", e);
        }
    }

    public static synchronized void stop() {
        if (server != null) {
            server.stop(0);
            server = null;
        }
    }

    private static void serve(HttpExchange exchange, String resourcePath, String contentType) throws IOException {
        try (InputStream inputStream = LocalAppServer.class.getResourceAsStream(resourcePath)) {
            if (inputStream == null) {
                byte[] notFound = "Not found".getBytes(StandardCharsets.UTF_8);
                exchange.getResponseHeaders().add("Content-Type", "text/plain");
                exchange.sendResponseHeaders(404, notFound.length);
                try (OutputStream os = exchange.getResponseBody()) {
                    os.write(notFound);
                }
                return;
            }
            byte[] bytes = inputStream.readAllBytes();
            exchange.getResponseHeaders().add("Content-Type", contentType + "; charset=UTF-8");
            exchange.sendResponseHeaders(200, bytes.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(bytes);
            }
        }
    }
}
