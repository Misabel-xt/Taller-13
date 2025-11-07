package Errores;

public class Main {
    public static void main(String[] args) {
        /*ClaseQueImplementa c1 = new ClaseQueImplementa();
        c1.dia();
        c1.noche();*/

        //Objeto de clase abstracta con metodos default
        ClaseHeredaAbstracta c2 = new ClaseHeredaAbstracta();
        c2.saludar();
        c2.despedirse();
    }
}
