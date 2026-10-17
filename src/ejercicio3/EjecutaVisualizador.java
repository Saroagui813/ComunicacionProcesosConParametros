package ejercicio3;

import org.iesalandalus.programacion.utilidades.Entrada;
import java.io.*;

public class EjecutaVisualizador {
    public static void main(String[] args) {
        EjecutaVisualizador mostrarCadena = new EjecutaVisualizador();
        try {
            mostrarCadena.comprobarVisualizador();
        } catch (IOException e) {
            System.err.println("Error de entrada o salida: " + e.getMessage());
        } catch (InterruptedException e) {
            System.err.println("La espera del proceso ha sido interrumpida: " + e.getMessage());
        }
    }

    public void comprobarVisualizador() throws IOException, InterruptedException {
        System.out.print("Introduce una cadena: ");
        String cadena = Entrada.cadena();

        // He buscado que para que lea las tildes hay que forzar la codificación UTF-8 en la salida (sout) del hijo,
        // ya que el padre lee en UTF-8, para ello se escribe el comando "-Dstdout.encoding=UTF-8", asi el sout está escrito en UTF-8
        // en vez de Cp1252 que es como escribe.
        ProcessBuilder pb = new ProcessBuilder("java", "-Dstdout.encoding=UTF-8", "ejercicio3.Visualizador");

        // Le pasamos el primer y segundo parametro, si cambiamos el segundo le podemos decir cuantas veces queremos que imprima el texto
        pb.command().add(cadena);
        pb.command().add("5");

        pb.directory((new File("out/production/ComunicacionProcesosConParametros")));
        Process proceso = pb.start();

        BufferedReader br = new BufferedReader(new InputStreamReader(proceso.getInputStream()));

        String linea;
        while((linea = br.readLine()) != null) {
            System.out.println(linea);
        }
        int numeroSalida = proceso.waitFor();
        System.out.println(salida(numeroSalida));
    }

    public static String salida(int codigoSalida) {
        String textoSalida;
        switch (codigoSalida) {
            case 0 -> textoSalida = "Valor de salida: 0\nFinal Correcto";
            case 1 -> textoSalida = "Valor de salida: 1\nFinal Incorrecto";
            default -> textoSalida = "Valor de salida inesperado";
        }
        return textoSalida;
    }
}
