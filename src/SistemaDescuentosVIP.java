import java.util.Scanner;

public class SistemaDescuentosVIP {
    public static void main(String[] args) {
        System.out.println("*** Sistema Descuentos VIP ***");
        final var NO_PRODUCTOS_DESCUENTO = 10;
        var consola = new Scanner(System.in);
        System.out.print("Cuantos productos compraste hoy ?");
        var cantidadProductos = Integer.parseInt(consola.nextLine());
        System.out.print("Tienes la membresia de la tienda ( True / False): ");
        var tienesMembresia = Boolean.parseBoolean(consola.nextLine());

        var esElegibleDescuento = cantidadProductos >= NO_PRODUCTOS_DESCUENTO && tienesMembresia;
        System.out.println("Tienes aacceso al descuento VIP?  " + esElegibleDescuento);
    }
}
