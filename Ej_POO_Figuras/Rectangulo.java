public class Rectangulo extends Figura{

    double base;
    double altura;

    //Constructor
    public Rectangulo(double base, double altura){
        this.base=base;
        this.altura=altura;
    }

    @Override
    public double calcularArea(){
        return base * altura;
    }

    @Override
    public String toString(){
        return "Rectángulo (base = " + base + ", altura = " + altura + ")";
    }
}
