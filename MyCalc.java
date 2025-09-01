
import java.util.Scanner;

class MyCalc {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char again;
        do {
            System.out.print("Enter the first number: ");
            double a = scanner.nextDouble();//tova chete user input v java, v sluchaq double chislo
            System.out.print("Enter the second number: ");
            double b = scanner.nextDouble();
            System.out.print("Enter an operator (+, -, *, /): ");
            char operator = scanner.next().charAt(0);//tova chete char type user input
            double result;
            System.out.print("RESULT: ");
            // adekvaten switch case loop

            switch (operator) {
                case '+':
                    result = a + b;
                    System.out.println(result);
                    break;
                case '-':
                    result = a - b;
                    System.out.print(result);
                    break;
                case '*':
                    result = a * b;
                    System.out.print(result);
                    break;
                case '/':
                    if (b != 0) {
                        result = a / b;
                        System.out.print(result);
                    } else {
                        System.out.println("Error: Division by zero");
                    }
                    break;
                default:
                    System.out.println("Invalid operator");
                    break;
            }
            System.out.println("Again? (y/n)");
            again = scanner.next().charAt(0);
        } while (again == 'y' || again == 'Y');

    }
}
