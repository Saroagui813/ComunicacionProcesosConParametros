package ejercicio2;

import org.iesalandalus.programacion.utilidades.Entrada;

import java.io.*;

public class LectorTxt {
    public static void main(String[] args) {
        LectorTxt lector = new LectorTxt();
        try {
            lector.enviarTextoTransformador();
        } catch (IOException e) {
            System.err.println("Error de entrada o salida: " + e.getMessage());
        } catch (InterruptedException e) {
            System.err.println("La espera del proceso ha sido interrumpida: " + e.getMessage());
        }
    }

    public void enviarTextoTransformador() throws IOException, InterruptedException {
        System.out.print("Escribe texto: ");
        String texto = Entrada.cadena();

        ProcessBuilder constructorEscritor = new ProcessBuilder("java", "ejercicio2.TransformadorTxt");
        constructorEscritor.directory(new File("out/production/ComunicacionProcesosConParametros"));
        Process processEscritor = constructorEscritor.start();

        BufferedWriter escribirTransformador = new BufferedWriter(new OutputStreamWriter(processEscritor.getOutputStream()));
        BufferedReader leerTransformador = new BufferedReader(new InputStreamReader(processEscritor.getInputStream()));

        //Escribimos texto hasta que pongamos fin
        while (!texto.equalsIgnoreCase("fin")) {
            escribirTransformador.write(texto);
            escribirTransformador.newLine();
            escribirTransformador.flush();
            System.out.println(leerTransformador.readLine());
            System.out.print("Escribe texto: ");
            texto = Entrada.cadena();
        }
        escribirTransformador.close();
        // Leemos los posibles errores del hijo que salen por su salida de error
        BufferedReader erroresEscritor = new BufferedReader(new InputStreamReader(processEscritor.getErrorStream()));
        String lineaError;
        while ((lineaError = erroresEscritor.readLine()) != null) {
            System.err.println("Error del escritor: " + lineaError);
        }
        leerTransformador.close();
        erroresEscritor.close();
        // Se espera a que el hijo termine y comprueba su código de salida que sea 0 que significa que terminó correctamente
        int codigoSalida = processEscritor.waitFor();
        if (codigoSalida != 0) {
            System.out.println("El escritor ha terminado con error. Código de salida: " + codigoSalida);
        }

    }

}
