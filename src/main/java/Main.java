
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double A, B, C, DELTA = 0, X1 = 0, X2 = 0;

        A = sc.nextDouble();
        B = sc.nextDouble();
        C = sc.nextDouble();

        DELTA = B * B - 4 * A * C;

        X1 = (-B + Math.sqrt(DELTA)) / (2 * A);

        X2 = (-B - Math.sqrt(DELTA)) / (2 * A);

        if (DELTA >= 0 && A != 0) {
            System.out.println(String.format("R1 = %.5f", X1));
            System.out.println(String.format("R2 = %.5f", X2));
        } else {
            System.out.println("Impossivel calcular");
        }
    }

}

