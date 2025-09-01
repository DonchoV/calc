
import java.util.Scanner;

public class TempConvert {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char again = 0;
        do {
            System.out.print("Enter the value of temperature:");
            double a = scanner.nextDouble();
            System.out.print("Enter the unit of Temperature: (C - celsius, f - fahrenheit, k - kelvin)");
            char temp = scanner.next().charAt(0);
            if (temp == 'c' || temp == 'C') {
                System.out.print(a + " Celsius = ");
                System.out.println(a * 1.8 + 32 + " Fahrenheit");
                System.out.println(a + 273.15 + " Kelvin");
            } else if (temp == 'f' || temp == 'F') {
                System.out.print(a + " Fahrenheit = ");
                System.out.println((a - 32) * 0.5556 + "Celsius");
                System.out.println(((a - 32) * 0.5556) + 273.15 + " Kelvin");
            } else if (temp == 'k' || temp == 'K') {
                System.out.print(a + " Kelvin = ");
                System.out.println(a - 273.15 + " Celsius");
                System.out.println(((a - 273.15) * 1.8) + 32 + "Fahrenheit");
            }
            System.out.print("Convert again?(y/n)");
            again = scanner.next().charAt(0);

        } while (again == 'y' || again == 'Y');
    }
}
