import java.util.Scanner;

public class ValorDentroRango {
    public static void main(String[] args) {
        System.out.println("*** Valor Dentro Rango ***");
        final var MINIMO = 0;
        final var MAXIMO = 5;

        var consola = new Scanner(System.in);
        System.out.print("Ingresa un numero entre 0 y 5: ");
        var dato = Integer.parseInt(consola.nextLine());
            var estaDentroRango = ((dato >= MINIMO) && (dato <= MAXIMO));
        System.out.println("estaDentroRango? = " + estaDentroRango);


    }
}
