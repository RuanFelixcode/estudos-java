public class UsoCarro {

    public static void main(String[] args) {
        // valores para parametros
        double peso = 100;
        double altura = 20;
        String cor = "azul";

        Carro meuCarro = new Carro(peso,altura,cor);

        // usando metodos
        meuCarro.ligar();
        meuCarro.buzinar();
        meuCarro.freio();


        
    }
}