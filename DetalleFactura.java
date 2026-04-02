package ejercicios;

import java.text.DecimalFormat;
import java.util.Scanner;

public class DetalleFactura {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        DecimalFormat df = new DecimalFormat();

        System.out.println("Ingrese el nombre de su factura: ");
        String NombreFactura = scanner.nextLine();

        System.out.println("Ingrese el primer precio: ");
        double precio1 = scanner.nextDouble();
        System.out.println("Ingrese el segundo precio: ");
        double precio2 = scanner.nextDouble();

        double subtotal = precio1 + precio2;
        double total = (subtotal * 0.19) + subtotal;

        String mensaje = "Nombre de la factura: " + NombreFactura + "\nPrecio 1 = " + df.format(precio1) + "\nPrecio 2 = " + df.format(precio2) +
                "\nSubtotal (sin impuesto del 19%) = " + df.format(subtotal) + " ,Impuesto(19%) = " + df.format(subtotal * 0.19) + "\nTotal = " + df.format(total);

        System.out.println(mensaje);
    }
}
