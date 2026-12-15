import java.util.Scanner;

public class UsoFor {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite um numero e veja a tabuada:");

        int numero_escolhido = entrada.nextInt();

        for (int i = 1; i <= 10; i++) {

            int resultado = numero_escolhido * i;

            System.out.println(
                String.format("%d x %d = %d",
                numero_escolhido, i, resultado)
            );
        }

        entrada.close();
    }
}