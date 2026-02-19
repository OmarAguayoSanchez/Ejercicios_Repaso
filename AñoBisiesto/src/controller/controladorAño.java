package controller;

import model.modeloAño;
import view.VistaAño;

public class controladorAño {

    private modeloAño modelo;
    private VistaAño vista;

    public controladorAño(modeloAño modelo, VistaAño vista) {
        this.modelo = modelo;
        this.vista = vista;
    }
    public void iniciar() {
        int contador = 0;
        int añoInicio = vista.pedirAnio("Ingresa el año de inicio");
        int añoFin = vista.pedirAnio("Ingresa el año de fin");
        for (int i = añoInicio; i <= añoFin; i++) {
            if (modelo.calcularBisiesto(i)) {
                contador++;
            }
        }
        vista.mostrarResultado(añoInicio, añoFin, contador);
    }

}
