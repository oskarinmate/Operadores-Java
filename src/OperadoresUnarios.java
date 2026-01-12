public class OperadoresUnarios {
    public static void main(String[] args) {
        System.out.println("*** Operadores Unarios ***");
        int a = 3, b= -2, resultado;
        var c = true;
        // operador unario +
        resultado = +a;
        System.out.println("resultado +a= " + resultado);
        // operador unario -
        resultado = -a;
        System.out.println("resultado -a= " + resultado);


        // Operadores unarios de incremento / decremento
        a = 3;
        resultado = ++a; // primero se incrementa el valor
        System.out.println("resultado ++a= " + resultado);
        System.out.println("a ya se incremento = " + a);
        // Post-incremento
        a = 3;
        resultado = a++;
        System.out.println("resultado a++ = " + resultado);
        System.out.println("a en este momento se incrementa = " + a);

        // Pre-decremento
        b = -2;
        resultado = --b;
        System.out.println("resultado --b = " + resultado);
        System.out.println("b ya se decremento = " + b);
        // Post-decremento
        b = -2;
        resultado = b--;
        System.out.println("resultado --b = " + resultado);
        System.out.println("b en este momento de decrementa = " + b);





    }
}
