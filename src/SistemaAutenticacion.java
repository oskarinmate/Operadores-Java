import java.util.Scanner;

public class SistemaAutenticacion {
    public static void main(String[] args) {

        var consola = new Scanner(System.in);
        final var USUARIO_VALIDO = "admin";
        final var PASSWORD_VALIDA = 123456;


        System.out.println("*** Sistema de Autenticación ***");

        System.out.print("Cual es tu usuario ? ");
        var usuario = consola.nextLine();
        System.out.print("Cual es tu password ? ");
        var password = Double.parseDouble(consola.nextLine());
        var mismosDatos = (usuario.equals(USUARIO_VALIDO) && (password == PASSWORD_VALIDA) );

        System.out.print("Datos son correctos ? " + mismosDatos);



    }
}
