package Errores;

public abstract class ClaseAbstracta {

    default void saludar (){
        System.out.println("Hola!");
    }

    default void despedirse(){
        System.out.println("Adios!");
    }

}
