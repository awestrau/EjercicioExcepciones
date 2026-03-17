





package servicios;

import excepciones.*;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class RegistroErrores {

    public static void registrar(Exception e) {
        String archivo = "errores.log";
        try (FileWriter fw = new FileWriter(archivo, true);
             PrintWriter pw = new PrintWriter(fw)) {
             
            String fecha = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            pw.println("[" + fecha + "] " + e.getClass().getSimpleName() + " - " + e.getMessage());
            
        } catch (IOException ioException) {
            System.err.println("Error al escribir en el archivo de logs: " + ioException.getMessage());
        }
    }
}
