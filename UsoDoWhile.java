public class UsoDoWhile {

    public static void main(String[] args) {

        int opcao = 0;

        do { // codigo dentro do do 
            System.out.println("1 - Cadastrar usuário");
            System.out.println("2 - Consultar usuário");
            System.out.println("3 - Sair");

            opcao += 1;

        } while (opcao != 3); // while pra repetição

    }
}