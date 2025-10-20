import java.util.Scanner;
public class Calculator  {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the first number:");
        double number1 = scanner.nextDouble();

        System.out.println("Enter the second number:");
        double number2 = scanner.nextDouble();
        System.out.println("Choose an operation (+, -, *, /):");
        char operation = scanner.next().charAt(0);

        double result;

        switch (operation) {
            case '+':
                result = number1 + number2;
                System.out.println("Result: " + result);
                break;
            case '-':
                result = number1 - number2;
                System.out.println("Result: " + result);
                break;
            case '*':
                result = number1 * number2;
                System.out.println("Result: " + result);
                break;
            case '/':
                if (number2 == 0) {
                    System.out.println("Error: division by zero is not allowed.");
                } else {
                    result = number1 / number2;
                    System.out.println("Result: " + result);
                }
                break;
            default:
                System.out.println("Error: unknown operation.");
        }

        scanner.close();
    }
}
