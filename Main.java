import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        //System.out.println("This is a calculator");
        Scanner s=new Scanner(System.in);
        Calculator calc = new Calculator();
        while (true) {
            System.out.print("Enter two numbers with a space in between: ");
            int myInt = s.nextInt();
            int myInt2 = s.nextInt();
            System.out.print("Input the operator you want (1 = +, 2 = -, 3 = *, 4 = /, 5 = %): ");
            int operator = s.nextInt();
            if (operator == 1) {
                calc.add(myInt, myInt2);
            }
            else if (operator == 2) {
                calc.subtract(myInt, myInt2);
            }
            else if (operator == 3) {
                calc.multiply(myInt, myInt2);
            }
            else if (operator == 4) {
                calc.divide(myInt, myInt2);
            }
            else if (operator == 5) {
                calc.mod(myInt, myInt2);
            }
            System.out.print("Do you want to continue? (0 = No, 1 = Yes): ");
            int continued = s.nextInt();
            if (continued == 0) {
                break;
            }
        }

    }
}
class Calculator {
    int x;

    public Calculator() {
        x=5;
        System.out.println("Welcome to calculator");
    }

    public void add(int num1, int num2) {
        System.out.println("The sum of " + num1 + " and " + num2 + " is " + (num1 + num2));
    }
    public void subtract(int num3, int num4) {
        System.out.println("The difference of " + num3 + " and " + num4 + " is " + (num3 - num4));
    }
    public void multiply(int num5, int num6) {
        System.out.println("The product of " + num5 + " and " + num6 + " is " + (num5 * num6));
    }
    public void divide(int num7, int num8) {
        System.out.println("The quotient of " + num7 + " and " + num8 + " is " + ((double)num7 / num8));
    }
    public void mod(int num9, int num10) {
        System.out.println("The remainder when " + num9 + " is divided by " + num10 + " is " + (num9%num10));
    }
}