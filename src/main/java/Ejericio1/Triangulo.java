package Ejericio1;

public class Triangulo extends Figura {

    public Triangulo(double base, double altura){
        super(base, altura);
    }

    @Override
    public double calcularArea(){
        return (base*altura) / 2;
    }

    @Override
    public void mostrarArea(){
        System.out.println("El area del triangulo es: " + calcularArea());
    }

}
