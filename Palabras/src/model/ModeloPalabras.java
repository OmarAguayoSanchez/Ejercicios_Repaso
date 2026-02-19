
package model;

public class ModeloPalabras {

    public String compararPalabras(String palabra1, String palabra2) {
        int largo1 = palabra1.length();
        int largo2 = palabra2.length();

        if (largo1 > largo2) {
            int diferencia = largo1 - largo2;
            return "La palabra " + palabra1 + " tiene " + diferencia + " letras más que " + palabra2;
        } else if (largo2 > largo1) {
            int diferencia = largo2 - largo1;
            return "La palabra " + palabra2 + " tiene " + diferencia + " letras más que " + palabra1;
        } else {
            return "Las dos palabras tienen el mismo largo";
        }
    }
}