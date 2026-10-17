package ejercicio4;

import org.iesalandalus.programacion.utilidades.Entrada;

import java.io.*;

public class GeneraAleatorios {
    public static void main(String[] args) {
        GeneraAleatorios numeroAleatorio = new GeneraAleatorios();
        try {
            numeroAleatorio.enviarTexto();
        } catch (IOException e) {
            System.err.println("Error de entrada o salida: " + e.getMessage());
        } catch (InterruptedException e) {
            System.err.println("Se ha interrumpido el programa");
        }
    }

    public void enviarTexto() throws IOException, InterruptedException {
        System.out.print("Escribe texto: ");
        String texto = Entrada.cadena();

        if (texto.isBlank()) {
            System.out.println("Tienes que escribir algo, sino escribe 'fin' para finalizar");
        }

        ProcessBuilder proceso = new ProcessBuilder("java", "ejercicio4.Aleatorios");
        proceso.directory(new File("out/production/ComunicacionProcesosConParametros"));
        Process procesoEscritor = proceso.start();

        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(procesoEscritor.getOutputStream()));
        BufferedReader br = new BufferedReader(new InputStreamReader(procesoEscritor.getInputStream()));

        while (!texto.equalsIgnoreCase("fin")) {
            bw.write(texto);
            bw.newLine();
            bw.flush();
            System.out.println(br.readLine());
            System.out.print("Escribe texto: ");
            texto = Entrada.cadena();
        }

        br.close();
        br.close();

        int codigoSalida = procesoEscritor.waitFor();
        if (codigoSalida != 0) {
            System.out.println("El escritor ha terminado con error. Código de salida: " + codigoSalida);
        }
    }
}
