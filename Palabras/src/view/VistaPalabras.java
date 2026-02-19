
package view;

import java.util.Scanner;

public class VistaPalabras {
    private Scanner sc;

    public VistaPalabras() {
        this.sc = new Scanner(System.in);
    }

    public String pedirPalabra(String numeroPalabra) {
        System.out.print("Palabra " + numeroPalabra + ": ");
        return sc.next(); 
    }

    public void mostrarResultado(String mensaje) {
        System.out.println(mensaje);
    }
}
