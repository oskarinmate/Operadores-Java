import java.util.Scanner;

public class AreaPerimetroRectangulo {
    public static void main(String[] args) {
        var consola = new Scanner(System.in);

        System.out.println("*** Calcular el Area y Perimetro Rectángulo");
        System.out.println("Ingresa la base: ");
        var medidaBase = Double.parseDouble(consola.nextLine());
        System.out.println("Ingresa la altura: ");
        var medidaAltura = Double.parseDouble(consola.nextLine());
        // Calculos
        var area = medidaAltura * medidaBase;
        var perimetro = (medidaAltura + medidaBase) * 2;
        // Resultados
        System.out.println("area del Rectángulo = " + area);
        System.out.println("perimetro del Rectángulo = " + perimetro);


    }
}
