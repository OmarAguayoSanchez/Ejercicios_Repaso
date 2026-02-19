
import controller.ControladorPalabras;
import model.ModeloPalabras;
import view.VistaPalabras;

public class Main {
    public static void main(String[] args) {
        ModeloPalabras modelo = new ModeloPalabras();
        VistaPalabras vista = new VistaPalabras();
        
        ControladorPalabras controlador = new ControladorPalabras(modelo, vista);
        
        controlador.iniciar();
    }
}