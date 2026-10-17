package ejercicio4;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Random;

public class Aleatorios {
    public static void main(String[] args) {
        try {
            Random aleatorio = new Random();
            BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
            while (br.readLine() != null) {
                System.out.println(aleatorio.nextInt(11));
            }
            br.close();
        } catch (IOException e) {
            System.err.println("Error de entrada o salida: " + e.getMessage());
        }
    }
}
