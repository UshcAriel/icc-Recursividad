public class App {
    public static void main(String[] args) throws Exception {

        System.err.println("Suma recursiva del 5");
        int res = runEjercicios1(5);
        System.err.println(res);



        // Escribe una funcion recursiva que calcule la suma de
        // todos los numeros enteros consecutivos desde 1 hast
        // la funcion debe devolber 1 + 2 + 3 + 4 + 5 = 15

        System.err.println("Ejercicio 2");
        int res2 = runEjercicios2(2,4);
        System.err.println(res2);
        
        
    }

    private static int runEjercicios1(int n){
            if (n == 1) {
                return 1;
            }
            int res = n + runEjercicios1(n-1);
            System.err.println("");
            return res;


    }

    // Potencia de un numero: Escribe una funcion recursiva que calcule
    // la potencia de un numero base elevado a un exponente entero exponente.
    // Por ejemplo, si base es 2 y esponente es 3, la funcion debe devolver 2^3 = 8.

    private static int runEjercicios2(int base , int exponente){

        if (exponente == 1) {
            return base;
            
        }

        return base * runEjercicios2(base, exponente - 1);


    }
}
