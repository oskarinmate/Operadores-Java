import java.util.Scanner;

public class SistemaPrestamoLibros {
    public static void main(String[] args) {
        System.out.println("*** SistemaPrestamoLibros *** ");

        final var DISTENCIA_PERMITIDA_KM = 3;
        var consola = new Scanner(System.in);

        System.out.print("Cuentas con credencial de estudiante (true / false): ");
        var tienesCredencial =  Boolean.parseBoolean(consola.nextLine());

        System.out.println("A cuantos kilometros vives de la biblioteca?: ");
        var distanciaBibliotecaKm = Integer.parseInt(consola.nextLine());

        var esElegiblePrestamoLibro = tienesCredencial || distanciaBibliotecaKm <= DISTENCIA_PERMITIDA_KM;
        System.out.println("Eres elegible para prestamos de libros? : " + esElegiblePrestamoLibro);

    }
}
