import java.util.Scanner;

public class Calculator {

    public static void main() {
        Calculate();
    }

    public static void Calculate() {
        Scanner scanner = new Scanner(System.in);
        int operand1 = scanner.nextInt();
        while (true) {
            char operation = scanner.next().charAt(0);
            int operand2 = scanner.nextInt();
            switch (operation) {
                case ('+'):
                    operand1 = operand1 + operand2;
                    break;
                case ('-'):
                    operand1 = operand1 - operand2;
                    break;
                case ('*'):
                    operand1 = operand1 * operand2;
                    break;
                case ('/'):
                    operand1 = operand1 / operand2;
                    break;
                default:
                    System.out.println("Ошибка!");
                    break;
               }
               System.out.println(operand1);
               System.out.println(")))))");
        }
    }
}