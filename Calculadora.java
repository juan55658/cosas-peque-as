package ejercicios;

import javax.swing.*;
import java.text.DecimalFormat;
import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        DecimalFormat dc = new DecimalFormat();
        try {
            int Num1 = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el primer numero: "));
            int Num2 = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el segundo numero: "));
            double suma = Num1 + Num2; double resta = Num1 - Num2; double multiplicación = Num1 * Num2;double Division = Num1 / Num2;

            JOptionPane.showMessageDialog(null,"Suma = " + suma +
                    "\nresta = " + resta +
                    "\nMultiplicacion = " + multiplicación +
                    "\nDivision = " + Division);

        } catch (Exception e){
            System.out.println("Error. Intente de nuevo");
        }



    }
}
