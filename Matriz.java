public class Matriz {

    public static void main(String[] args) {

        int[][] matriz = new int[4][4];

        // Preenchendo a matriz
        int contador = 1;

        for (int i = 0; i < 4; i++) {

            for (int j = 0; j < 4; j++) {

                matriz[i][j] = contador;
                contador++;

            }
        }

        // Percorrendo e imprimindo
        for (int i = 0; i < 4; i++) {

            for (int j = 0; j < 4; j++) {

                System.out.print(matriz[i][j] + "\t");

            }

            System.out.println();
        }
    }
}