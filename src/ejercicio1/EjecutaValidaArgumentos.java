package ejercicio1;

import org.iesalandalus.programacion.utilidades.Entrada;

import java.io.*;

public class EjecutaValidaArgumentos {
    public static void main(String[] args) {
        EjecutaValidaArgumentos validaArgumentos = new EjecutaValidaArgumentos();
        try {
            validaArgumentos.enviarTextoTransformador();
        } catch (IOException e) {
            System.err.println("Error de entrada o salida: " + e.getMessage());
        } catch (InterruptedException e) {
            System.err.println("La espera del proceso ha sido interrumpida: " + e.getMessage());
        }
    }

    public void enviarTextoTransformador() throws IOException, InterruptedException {
        System.out.print("Escribe una cadena, un número o nada: ");
        String texto = Entrada.cadena();

        ProcessBuilder constructorEscritor = new ProcessBuilder("java", "ejercicio1.ValidaArgumentos");

        // Codigo comprobar si texto esta vacio
        if (!texto.isBlank()) {
            constructorEscritor.command().add(texto);
        }

        constructorEscritor.directory(new File("out/production/ComunicacionProcesosConParametros"));
        Process processEscritor = constructorEscritor.start();

        // Se espera a que el hijo termine y comprueba su código de salida
        int codigoSalida = processEscritor.waitFor();
        System.out.println("Valor de salida: " + codigoSalida);
        System.out.println(mensajeSalida(codigoSalida));
    }

    private static String mensajeSalida(int codigoSalida) {
        String mensajeSalida;
        switch (codigoSalida) {
            case 1:
                mensajeSalida = "No hay argumentos...";
                break;
            case 2:
                mensajeSalida = "Es una cadena...";
                break;
            case 3:
                mensajeSalida = "Número menor que 0...";
                break;
            case 4:
                mensajeSalida = "Número mayor o igual que 0...";
                break;
            default:
                mensajeSalida = "No se ha encontrado";
        }
        return mensajeSalida;
    }
}
