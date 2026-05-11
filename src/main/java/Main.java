
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        StringBuilder sb = new StringBuilder();
        int igual = 0;
        int contadorPos;
        int contadorNeg;

        do {
            int[][] matriz = new int[n][n];

            for (int i = 0; i < n; i++) {
                contadorNeg = i + 1;
                contadorPos = 2;
                for (int j = 0; j < n; j++) {
                    if (i == j) {
                        igual = j + 1;
                        matriz[i][j] = 1;
                    } else if (i != j && j < igual) {
                        matriz[i][j] = contadorNeg;
                        contadorNeg--;
                    } else if (i != j && j >= igual) {
                        matriz[i][j] = contadorPos;
                        contadorPos++;
                    }
                }
            }

            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (j == 0) {
                        sb.append(String.format("%3d", matriz[i][j]));
                    } else {
                        sb.append(String.format(" %3d", matriz[i][j]));
                    }
                }
                sb.append("\n");
            }
            sb.append("\n");

            System.out.print(sb.toString());
            sb.setLength(0);
            n = sc.nextInt();
        } while (n != 0);
    }
}
