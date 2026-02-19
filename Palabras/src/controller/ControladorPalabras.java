package controller;

import model.ModeloPalabras;
import view.VistaPalabras;

public class ControladorPalabras {

    private ModeloPalabras modelo;
    private VistaPalabras vista;

    public ControladorPalabras(ModeloPalabras modelo, VistaPalabras vista) {
        this.modelo = modelo;
        this.vista = vista;
    }

    public void iniciar() {
        String p1 = vista.pedirPalabra("1");
        String p2 = vista.pedirPalabra("2");
        String resultado = modelo.compararPalabras(p1, p2);
        vista.mostrarResultado(resultado);
    }
}
