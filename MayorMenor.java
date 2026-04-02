package ejercicios;

import java.text.DecimalFormat;
import java.util.Scanner;

public class MayorMenor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DecimalFormat dc = new DecimalFormat();
        try {
            System.out.println("Ingrese el primer numero: ");
            double Num1 = sc.nextDouble();
            System.out.println("Ingrese el segundo numero: ");
            double Num2 = sc.nextDouble();

            if (Num1 > Num2) {
                System.out.println("El numero " + dc.format(Num1) + " es mayor a el numero " + dc.format(Num2));
            } else if (Num1 < Num2) {
                System.out.println("El numero " + dc.format(Num1) + " es menor a el numero " + dc.format(Num2));
            } else {
                System.out.println("El numero " + dc.format(Num1) + " y el numero " + dc.format(Num2) + " son iguales.");
            }
        } catch (Exception e){
            System.out.println("Error. Intente de nuevo");
        }



    }
}

