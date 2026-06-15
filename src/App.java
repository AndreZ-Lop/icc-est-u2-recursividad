public class App {
    public static void main(String[] args) throws Exception {

        System.out.println(" === EJERCICIO 1 ===");
        
        System.out.println( " = " + runEjercicio1(5));

        System.out.println(" === EJERCICIO 2 ===");

        System.out.println(runEjercicio2(2,31));
    }
    // Escribe una funcion recursiva que calcula la suma de
    // todos lo numeors enteros consecutivos dese 1 hasta
    // un numero dado n.

    private static int runEjercicio1(int n){
        // Caso Base
        if(n == 1){
            System.out.print(n);
            return 1;
        }
        int res = n + runEjercicio1(n-1);
        System.out.print(n + " + ");
        return res;
    }

    // Potencia de numero: Escribre una funcion recursiva que calcule
    // la potencia de un numero base elevado a un exponente entero.

    private static long runEjercicio2(long base, long exponente){
        if (exponente == 1){
            System.out.print(base + "^" + exponente + " = ");
            return base;
        }
        System.out.print(base + "^" + exponente + " * ");
        return base * runEjercicio2(base, exponente - 1 );
    }
}
