import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.time.Duration;

public class Inspector {
    public static void main(String[] args){
        HttpClient cliente = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(3)) // para conectar
                .followRedirects(HttpClient.Redirect.NORMAL) // sigue los 301 y 302
                .build();
        HttpRequest peticion = HttpRequest.newBuilder()
                .uri(URI.create("https://google.com"))
                .timeout(Duration.ofSeconds(4)) // para recibir la respuesta
                .GET()
                .build();
        try {
            HttpResponse<String> r = cliente.send(peticion,
                    HttpResponse.BodyHandlers.ofString());
            System.out.println("Código: " + r.statusCode());
        } catch (HttpTimeoutException e) { // ANTES que IOException
            System.err.println("El servidor tarda demasiado");
        } catch (IOException e) {
            System.err.println("Error de red: " + e.getMessage());
        } catch (InterruptedException e) {
            System.err.println("Interrumpido");
        }catch (IllegalArgumentException e){
            System.err.println(e.getMessage());
        }
    }
}
