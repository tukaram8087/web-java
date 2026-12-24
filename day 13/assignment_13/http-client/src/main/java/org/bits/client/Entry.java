package org.bits.client;

import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

public class Entry {
    public static void main(String[] args) {
        HttpClient client = HttpClient.newHttpClient();
        try {
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create("http://localhost:8080/book?name=temporibus"))
                    .GET()
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            if (response.statusCode() == 200) {
                System.out.println("Response Received (/book):");
                System.out.println(response.body());
            } else {
                System.out.println("Error (/book): " + response.statusCode());
            }
            
            String user = args.length >= 2 ? args[0] : "secuser";
            String pass = args.length >= 2 ? args[1] : "sec@123";
            String auth = Base64.getEncoder().encodeToString(
                    (user + ":" + pass).getBytes(StandardCharsets.UTF_8));
            HttpRequest securedReq = HttpRequest.newBuilder()
                    .uri(URI.create("http://localhost:8080/books"))
                    .header("Authorization", "Basic " + auth)
                    .GET()
                    .build();
            HttpResponse<String> securedResp = client.send(securedReq, HttpResponse.BodyHandlers.ofString());
            System.out.println("Secured (/books) HTTP " + securedResp.statusCode() + ": " + securedResp.body());
        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }
}
