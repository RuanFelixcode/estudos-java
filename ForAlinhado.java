import java.util.Scanner;

public class ForAlinhado {

    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);

        System.out.println("Digite o primeiro numero:");
        int numero_um = entrada.nextInt();

        System.out.println("Digite o segundo numero:");
        int numero_dois = entrada.nextInt();

        for (int i = numero_um; i <= numero_dois; i++) {

            System.out.println("\nTabuada do " + i);

            for (int s = 1; s <= 10; s++) {

                int resultado = i * s;

                System.out.println(
                    String.format("%d x %d = %d", i, s, resultado)
                );
            }
        }

        entrada.close();
    }
}