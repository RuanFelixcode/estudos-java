public class Carro{

double peso;
double altura;
String cor;

    public Carro(double peso,double altura,String cor){

        this.peso = peso;
        this.altura = altura;
        this.cor = cor;

    }


void buzinar(){
    System.out.println("buzinando");

}

void ligar(){
    System.out.println("ligando carro");

}

void freio(){
    System.out.println("freiando");
}

}