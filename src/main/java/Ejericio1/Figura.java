package Ejericio1;
/*1. Define una clase abstracta Figura con un método abstracto calcularArea.
2. Crea dos clases derivadas (Rectangulo y Triangulo) que extiendan Figura y
proporcionen sus propias implementaciones de calcularArea.
3. Crea una clase de prueba que instancie objetos de Rectangulo y Triangulo
y muestre sus áreas.
*/

public abstract class Figura {

    protected double base;
    protected double altura;

    public Figura(double base, double altura){
        setBase(base);
        setAltura(altura);
    }

    public void setBase(double base){
        if(base > 0){
            this.base = base;
        }else {
            System.out.println("Error, la base no puede ser menor ni igual 0");
        }
    }

    public void setAltura(double altura){
        if(altura > 0){
            this.altura = altura;
        }else {
            System.out.println("Error, la altura no puede ser menor ni igual 0");
        }
    }
    public abstract double calcularArea();

    public abstract void mostrarArea();
}
