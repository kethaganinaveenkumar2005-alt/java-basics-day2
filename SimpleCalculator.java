import java.util.Scanner;

class SimpleCalculator {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter operator (+ - * /): ");
        char op = sc.next().charAt(0);

        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        if (op == '+') {
            System.out.println("Result = " + (num1 + num2));
        }
        else if (op == '-') {
            System.out.println("Result = " + (num1 - num2));
        }
        else if (op == '*') {
            System.out.println("Result = " + (num1 * num2));
        }
        else if (op == '/') {
            if (num2 == 0) {
                System.out.println("Error: Division by zero not allowed");
            } else {
                System.out.println("Result = " + (num1 / num2));
            }
        }
        else {
            System.out.println("Error: Invalid operator");
        }

        sc.close();
    }
}