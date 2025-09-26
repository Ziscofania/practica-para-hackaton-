import java.util.Scanner;
public class ejercicios {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("digita 3 numeros enteros");

            int num1 = scanner.nextInt();
            int num2 = scanner.nextInt();
            int num3 = scanner.nextInt();

            System.out.println("salida:" + (num1 + num2 + num3));
        }

    }
}
