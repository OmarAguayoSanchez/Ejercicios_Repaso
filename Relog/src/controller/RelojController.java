
package controller;

import model.RelojModel;
import view.RelojView;

public class RelojController {
    private RelojModel model;
    private RelojView view;

    public RelojController(RelojModel model, RelojView view) {
        this.model = model;
        this.view = view;
    }

    public void iniciar() {
        int t = view.pedirHoraActual();
        int h = view.pedirHorasSumar();

        int resultado = model.calcularNuevaHora(t,h);

        view.mostrarResultado(h, resultado);
    }
}
