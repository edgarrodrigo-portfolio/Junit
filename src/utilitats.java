
public class utilitats {


    public static int suma(int a, int b) {
        return a + b;
    }

    public static int resta(int a, int b) {
        return a - b;
    }

    
    public static boolean esParell(int n) {
        return n % 2 == 0;
    }

    public static boolean esPositiu(int n) {
        return n > 0;
    }

    public static int divideix(int a, int b) {
        if (b == 0) {
            throw new IllegalArgumentException("No es pot dividir per zero");
        }
        return a / b;
    }

    public static String saludaSiNomValid(String nom) {
        if (nom == null || nom.trim().isEmpty()) return null;
        return "Hola, " + nom.trim() + "!";
    }

    public static int arrelQuadradaEntera(int n) {
        if (n < 0) throw new ArithmeticException("No existeix arrel quadrada entera de negatius");
        return (int) Math.sqrt(n);
    }

    public static String trobaInicial(String text) {
        if (text == null || text.trim().isEmpty()) return null;
        return text.trim().substring(0, 1);
    }
}
