package ejercicio2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class TransformadorTxt {
    public static void main(String[] args) {
        try {
            BufferedReader lector = new BufferedReader(new InputStreamReader(System.in));
            String texto = lector.readLine().toUpperCase();
            lector.close();
            String linea;
            while (linea = texto != null) {
                System.out.println(linea);
            }
        } catch (IOException e) {

        }
    }
}
