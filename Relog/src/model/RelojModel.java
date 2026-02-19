
package model;

public class RelojModel {
    private int horaActual;
    private int horasSumar;
    public int calcularNuevaHora(int horaActual , int horasSumar) {
        int horaFinal = (horaActual + horasSumar) % 12;
        if (horaFinal == 0) {
            return 12;
        }
        return horaFinal;
    }
}
