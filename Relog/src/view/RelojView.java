/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package view;

import java.util.Scanner;

public class RelojView {
    private Scanner scanner;

    public RelojView() {
        this.scanner = new Scanner(System.in);
    }

    public int pedirHoraActual() {
        System.out.print("Hora actual: ");
        return scanner.nextInt();
    }

    public int pedirHorasSumar() {
        System.out.print("Cantidad de horas: ");
        return scanner.nextInt();
    }

    public void mostrarResultado(int horasSumadas, int horaFinal) {
        System.out.println("En " + horasSumadas + " horas, el reloj marcara las " + horaFinal);
    }
}
