import java.util.Scanner;

// Lectura segura del teclado: nunca lanza excepción por texto inválido o vacío
public class Consola {

    // conversión de texto a entero o decimal si no devuelve null. 
    public static Integer aEntero(String texto) {
        if (texto == null) return null;
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static Double aDecimal(String texto) {
        if (texto == null) return null;
        try {
            double d = Double.parseDouble(texto.trim().replace(',', '.'));
            if (Double.isNaN(d) || Double.isInfinite(d)) return null;
            return d;
        } catch (NumberFormatException e) {
            return null;
        }
    }

    // Pregunta hasta que el número sea válido y esté entre min y max.
    public static int leerEntero(Scanner sc, String mensaje, int min, int max, int siSeAcaba) {
        while (true) {
            System.out.print(mensaje);
            if (!sc.hasNextLine()) {
                System.out.println();
                return siSeAcaba;
            }
            // es lo mismo pero para precios la conversión de decimales
            Integer n = aEntero(sc.nextLine());
            if (n != null && n >= min && n <= max) return n;
            System.out.println("Valor no válido. Escriba un número entre " + min + " y " + max + ".");
        }
    }

    public static double leerDecimal(Scanner sc, String mensaje, double min, double max) {
        while (true) {
            System.out.print(mensaje);
            if (!sc.hasNextLine()) {
                System.out.println();
                return min;
            }
            Double d = aDecimal(sc.nextLine());
            if (d != null && d >= min && d <= max) return d;
            System.out.println("Valor no válido. Escriba un número entre " + min + " y " + max + ".");
        }
    }

    // Pide texto no vacío y sin comas, porque la coma separa los campos en el csv.   
    public static String leerTexto(Scanner sc, String mensaje) 
    {
        while (true) {
            System.out.print(mensaje);
            if (!sc.hasNextLine()) {
                System.out.println();
                return "Sin nombre";
            }
            String t = sc.nextLine().trim();
            if (!t.isEmpty() && !t.contains(",")) return t;
            System.out.println("Escriba un texto sin comas.");
        }
    }
}
