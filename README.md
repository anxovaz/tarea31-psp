# Tarea 31 - Inspector HTTP

## Alumno

- Anxo Vázquez Lorenzo

## Asignatura

- PSP

## Main

El `main` pide al usuario una url y le muestra el código y significado de una petición `GET` con un tiempo máximo de `4 segundos`, además guarda el html de la respuesta y muestra la cantidad de caracteres de esa respuesta.

```java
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
            if(String.valueOf(r.statusCode()).startsWith("2")){
                guardarArchivo(r.body());
            }
```

La páginna va guardada en el `body`, así que la guardo usando un búffer de 4KB.

```java
private static void guardarArchivo(String web){
    try(BufferedWriter bw = new BufferedWriter(new FileWriter("pagina.html", false), 4096)){
        if (web != null){
            bw.write(web);
        }
    }catch (IOException e){
        System.out.println("Error al escribir el archivo: " + e.getMessage());
    }
}
```

El método que da la descripción del código utiliza un `switch-case` comparando el primer número.

```java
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
```

## Capturas

### URL Funcional

![func](./imgs/funcional.png)

Al abrir la `pagina.html` con un navegador:

![pag](./imgs/pagina.png)

### URL Inexistente en un servidor que existe

![404](./imgs/404.png)

### URL Mal escrita

![mal-escrita](./imgs/mal-escrita.png)

### URL que exceda el tiempo límite

![tiempo](./imgs/tiempo.png)

## Declaración de uso de IA

> No he necesitado IA para esta tarea


