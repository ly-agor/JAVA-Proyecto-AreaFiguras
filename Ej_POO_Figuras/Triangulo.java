public class Triangulo extends Figura{

    double base;
    double altura;

    //Constructor
    public Triangulo(double base, double altura){
        this.base=base;
        this.altura=altura;
    }

    @Override
    public double calcularArea(){
        return (base * altura)/2;
    }

    @Override
    public String toString(){
        return "Triángulo (base = " + base + ", altura = " + altura + ")";
    }
}
