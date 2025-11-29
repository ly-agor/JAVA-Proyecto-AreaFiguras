public class Circulo extends Figura{

    double radio;

    //Constructor
    public Circulo(double radio){
        this.radio=radio;
    }

    @Override
    public double calcularArea(){
        return Math.PI * (radio * radio);
    }

    @Override
    public String toString(){
        return "Círculo (radio = " + radio + ")";
    }

}
