
import java.util.Scanner;

public class InputHelper {
    private final Scanner scanner;

    public InputHelper(Scanner scanner) {
        this.scanner = scanner;
    }

    public int nextInt() {
        while (!scanner.hasNextInt()) {
            System.out.print("Entrada invalida. Digite um inteiro: ");
            scanner.next(); // descarta token invalido
        }
        int value = scanner.nextInt();
        scanner.nextLine(); // consome o restante da linha
        return value;
    }

    public double nextDouble() {
        while (!scanner.hasNextDouble()) {
            System.out.print("Entrada invalida. Digite um numero: ");
            scanner.next(); // descarta token invalido
        }
        double value = scanner.nextDouble();
        scanner.nextLine();
        return value;
    }

    public int nextPositiveInt(String prompt) {
        int value;
        do {
            System.out.print(prompt);
            value = nextInt();
            if (value <= 0) {
                System.out.println("Valor deve ser maior que zero.");
            }
        } while (value <= 0);
        return value;
    }
}
