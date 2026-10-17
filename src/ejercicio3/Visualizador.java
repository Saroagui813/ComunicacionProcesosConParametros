package ejercicio3;

public class Visualizador {
    public static void main(String[] args) {
        if (args.length > 0 && !args[0].isBlank()) {
            String cadena = args[0];
            int veces = Integer.parseInt(args[1]);
            for (int i = 1; i <= veces; i++) {
                System.out.printf("%d. %s%n", i, cadena);
            }
            System.exit(0);
        } else {
            System.out.println("Cadena introducida vacía");
            System.exit(1);
        }
    }
}
