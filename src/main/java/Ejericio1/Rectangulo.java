package Ejericio1;

public class Rectangulo extends Figura {

    public Rectangulo(double base, double altura){
        super(base, altura);
    }

    @Override
    public double calcularArea(){
        return base*altura;
    }

    @Override
    public void mostrarArea(){
        System.out.println("El area del rectangulo es: " + calcularArea());
    }
}
