import java.util.Scanner;

public class TiketVenta {
    public static void main(String[] args) {
        System.out.println("*** Generacion Tiket De Venta ***");
        var consola = new Scanner(System.in);

        System.out.println("Precio leche: ");
        var precioLeche = Double.parseDouble(consola.nextLine());
        System.out.println("Precio pan: ");
        var precioPan = Double.parseDouble(consola.nextLine());
        System.out.println("Precio lechuga: ");
        var precioLechuga = Double.parseDouble(consola.nextLine());
        System.out.println("Precio platanos: ");
        var precioplatanos = Double.parseDouble(consola.nextLine());

        System.out.println("Aplicar algun descuento (%)?: ");
        var descuentoPorsentaje = Integer.parseInt(consola.nextLine());

        // Cálculo subtotal (sin impuestos)
        var subtotal = precioLeche + precioLechuga + precioPan + precioplatanos;
        // Aplicar el descuento
        var descuento = subtotal * (descuentoPorsentaje/100.0);
        // Subtotal con descuento
        var subtotalConDescuento = subtotal-descuento;

        // Cálculo con Impuestos (16%)
        var impuesto = subtotalConDescuento* 0.16;
        var costoTotalCompra = subtotalConDescuento + impuesto;

        // Imprimir el ticket
        System.out.printf("""
                %n Ticket de Venta
                -------------
                Subtotal: $%.2f
                Descuento: $%.2f (%d%%)
                Impuesto (16%%): $%.2f
                Costo total de la compra: $%.2f
                """, subtotal,descuento,descuentoPorsentaje, impuesto,costoTotalCompra);



    }
}
