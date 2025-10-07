import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;

public class MyHttpWork {
    public static void main(String[] args) {
        CompletableFuture<HttpResponse<String>> response;
        try (HttpClient client = HttpClient.newHttpClient()) {
            HttpRequest request = HttpRequest.newBuilder()
//                    .uri(URI.create("https://httpbin.org"))
                    .uri(URI.create("https://httpbin.org/headers"))
                    .build();
            response = client.sendAsync(request, HttpResponse.BodyHandlers.ofString());
        }
        response.thenAccept(resp ->
        {
//            System.out.println("Response status code: " + resp.statusCode());
//            System.out.println("Response body: " + resp.body());
//            System.out.println("Headers: " + resp.headers());
//            System.out.println("Headers: " + resp.headers().map());
            System.out.println(resp.headers().map());
        }).join();

        response.exceptionally(e ->
        {
            System.out.println(e.getMessage());
            return null;
        });

    }
}
