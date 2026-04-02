package ejercicios;

import javax.swing.*;

public class condicionales {
    public static void main(String[] args) {
        Boolean valido = false;
        JOptionPane.showMessageDialog(null,"Bienvenido a el test para saber si su numero es positivo,negativo o cero" );
        while (!valido) {
            int Numero = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero: "));
            try {
                if (Numero > 0) {
                    JOptionPane.showMessageDialog(null,"El numero es positivo");
                } else if (Numero < 0) {
                    JOptionPane.showMessageDialog(null,"El numero es negativo");
                } else if (Numero == 0) {
                    JOptionPane.showMessageDialog(null,"El numero es cero");
                } else {
                    JOptionPane.showMessageDialog(null,"Ingrese un Numero Valido");
                }

            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null,"Error");
            }
        }
    }
}
