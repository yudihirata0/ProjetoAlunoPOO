import java.util.Scanner;
import java.util.InputMismatchException;

public class EntradaDados {

    static Scanner scanner = new Scanner(System.in);

    public static int lerInteiro(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                int n = scanner.nextInt();
                scanner.nextLine();
                return n;
            } catch (InputMismatchException e) {
                System.out.println("Digite um numero valido.");
                scanner.nextLine();
            }
        }
    }

    public static double lerDouble(String msg) {
        while (true) {
            try {
                System.out.print(msg);
                double n = scanner.nextDouble();
                scanner.nextLine();
                return n;
            } catch (InputMismatchException e) {
                System.out.println("Numero invalido.");
                scanner.nextLine();
            }
        }
    }

    public static String lerString(String msg) {
        System.out.print(msg);
        return scanner.nextLine();
    }
}