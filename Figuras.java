package ejercicios;

import java.util.Scanner;

public class Figuras {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Bienvenido al sistema de figuras");
        while (true) {
            System.out.println("Ingrese la figura que desea dibujar: " +
                    "\n1. Cuadrado" +
                    "\n2. Triangulo rectangulo" +
                    "\n3. Triangulo Completo" +
                    "\n4. Rectangulo" +
                    "\n5. Rombo" +
                    "\n6. Salir: ");
            String umihe = sc.nextLine();
            String Simbolo = "*";
            String espacio = " ";
            if (umihe.equalsIgnoreCase("1")) {
                System.out.println("Ingrese de cuantas filasxcolumnas lo quiere: ");
                int FXC = sc.nextInt();
                sc.nextLine();
                for (int i = 0; i < FXC; i++) {
                    System.out.println(Simbolo.repeat(FXC));
                }
            } else if (umihe.equalsIgnoreCase("2")) {
                System.out.println("Ingrese la altura que lo quiere: ");
                int H = sc.nextInt();
                sc.nextLine();
                for (int i = 0; i < H; i++) {
                    System.out.println(Simbolo.repeat(i+1));
                }
            } else if (umihe.equalsIgnoreCase("3")) {
                System.out.println("Ingrese la altura que lo quiere: ");
                int H2 = sc.nextInt();
                sc.nextLine();
                for (int k = 0;k < H2;k++) {
                    System.out.println(espacio.repeat(H2-(k+1)) + Simbolo.repeat(2*k+1));
                }
            } else if (umihe.equalsIgnoreCase("4")) {
                System.out.println("Ingrese la altura que lo quiere: ");
                int Altura = sc.nextInt();
                System.out.println("Ingrese la base que lo quiere: ");
                int Base = sc.nextInt();
                sc.nextLine();
                for (int j = 0; j < Altura;j++) {
                    System.out.println(Simbolo.repeat(Base));
                }
            } else if (umihe.equalsIgnoreCase("5")) {
                System.out.println("Ingrese la altura que quiere (hasta la mitad): ");
                int Rombo = sc.nextInt();
                sc.nextLine();
                for (int l = 0; l < Rombo;l++) {
                        System.out.println(espacio.repeat(Rombo - (l+1)) + Simbolo.repeat(2*l+1));
                }
                for (int t = Rombo; t > 0;t--) {
                    System.out.println(espacio.repeat(Rombo - t) + Simbolo.repeat(2*t-1));
                }
            } else if (umihe.equalsIgnoreCase("6")) {
                break;
            } else {
                System.out.println("Ingresa bien mamahuevo");
            }
        }
    }
}
