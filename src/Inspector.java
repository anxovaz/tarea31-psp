import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpTimeoutException;
import java.time.Duration;
import java.util.Scanner;

public class Inspector {
    /**
     * Main del programa
     * @param args
     */
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        sc.useDelimiter("\n");
        System.out.println("Introduce url de la web, ej: https://google.com:");
        String url = sc.nextLine();

        try{

        HttpClient cliente = HttpClient.newBuilder()
                .connectTimeout(Duration.ofSeconds(4)) // para conectar
                .followRedirects(HttpClient.Redirect.NORMAL)
                .build();
        HttpRequest peticion = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .timeout(Duration.ofSeconds(4)) // para recibir la respuesta
                .GET()
                .build();

            HttpResponse<String> r = cliente.send(peticion,
                    HttpResponse.BodyHandlers.ofString());
            System.out.println("Código: " + r.statusCode() + " - " + significadoCodigo(r.statusCode()));
            System.out.println("Número de caracteres: " + r.body().length());
            if(String.valueOf(r.statusCode()).startsWith("2")){ //la gguarda sólo si es correcta, código 2XX
                guardarArchivo(r.body());
            }
        } catch (HttpTimeoutException e) {
            System.out.println("Se ha excedido el tiempo límite");
        } catch (IOException e) {
            System.out.println("Error, el dominio " + url + " no existe o falló la resolución de nombres");
        } catch (InterruptedException e) {
            System.out.println("El hilo se ha interrumpido");
        }catch (IllegalArgumentException e){
            System.out.println("La url " + url + " no es válida");;
        }
    }

    /**
     * Guarda la web en el archivo pagina.html sobreescribiendo la anterior guardada (si es que había una)
     * @param web código de la web
     */
    private static void guardarArchivo(String web){
        try(BufferedWriter bw = new BufferedWriter(new FileWriter("pagina.html", false), 4096)){
            if (web != null){
                bw.write(web);
            }
        }catch (IOException e){
            System.out.println("Error al escribir el archivo: " + e.getMessage());
        }
    }

    /**
     * Método que, a partir de un código, devuelve el significado correspondiente
     * @param codigo
     * @return
     */
    private static String significadoCodigo(int codigo){
        String cod = String.valueOf(codigo);
        String num = cod.substring(0,1);
        switch (num){
            case "2":
                return "Éxito";
            case "3":
                return "Redirección";
            case "4":
                return "Error de cliente";
            case "5":
                return "Error del servidor";
            default:
                return "Código no reconocido";
        }
    }
}
