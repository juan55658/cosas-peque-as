package ejercicios;

import javax.swing.*;

public class ciclos {
    static void main(String[] args) {
    Boolean valido = false;
    int suma = 0;
    while(!valido) {
         int numero = Integer.parseInt(JOptionPane.showInputDialog("Ingrese hasta el numero que desea recorrer: "));
         if (numero != 0) {
             JOptionPane.showMessageDialog(null,"Su numero es " + numero);
             suma += numero;
         } else if (numero == 0) {
             JOptionPane.showMessageDialog(null,"su numero es cero y su suma total es = " + suma);
             break;
         }
    }

        }

    }
