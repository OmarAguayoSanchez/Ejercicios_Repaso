package view;

import java.util.Scanner;

public class VistaAño {

    private Scanner sc;

    public VistaAño() {
        this.sc = new Scanner(System.in);
    }

    public int pedirAnio(String mensaje) {
        System.out.print(mensaje + ": ");
        return sc.nextInt();
    }

    public void mostrarResultado(int inicio, int fin, int cantidad) {
        System.out.println("De " + inicio + " a " + fin + " = " + cantidad + " años bisiestos.");
    }
}
