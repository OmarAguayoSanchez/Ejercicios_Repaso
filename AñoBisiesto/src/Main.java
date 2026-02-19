
import controller.controladorAño;
import model.modeloAño;
import view.VistaAño;

public class Main {

    public static void main(String[] args) {

        modeloAño modelo = new modeloAño();
        VistaAño vista = new VistaAño();

        controladorAño controlador = new controladorAño(modelo, vista);

        controlador.iniciar();
    }
}
