package ejercicio2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class TransformadorTxt {
    public static void main(String[] args) {
        try {
            // Leemos el texto introducido
            BufferedReader lector = new BufferedReader(new InputStreamReader(System.in));
            String linea;
            // Comprobamos que no este vacío y lo asignamos a la variable línea,
            // imprimiéndolo por pantalla en mayúsculas
            while ((linea = lector.readLine()) != null) {
                System.out.println(linea.toUpperCase());
            }
            lector.close();
            // Captamos error de entrada o salida
        } catch (IOException e) {
            System.err.println("Error de entrada o salida: " + e.getMessage());
        }
    }
}
