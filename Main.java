import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ScientificCalculator calc = new ScientificCalculator();

        int choice;

        do {
            System.out.println("\n===== SCIENTIFIC CALCULATOR =====");
            System.out.println("1. Addition");
            System.out.println("2. Subtraction");
            System.out.println("3. Multiplication");
            System.out.println("4. Division");
            System.out.println("5. Square Root");
            System.out.println("6. Power");
            System.out.println("7. Sin");
            System.out.println("8. Cos");
            System.out.println("9. Tan");
            System.out.println("10. Modulus");
            System.out.println("11. Factorial");
            System.out.println("12. Logarithm (log10)");
            System.out.println("13. Natural Logarithm (ln)");
            System.out.println("14. Change Angle Mode");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            double a, b, result;
            int n;

            try {
                switch (choice) {

                    case 1:
                        System.out.print("Enter two numbers: ");
                        a = sc.nextDouble();
                        b = sc.nextDouble();
                        result = calc.add(a, b);
                        System.out.println("Result = " + result);
                        break;

                    case 2:
                        System.out.print("Enter two numbers: ");
                        a = sc.nextDouble();
                        b = sc.nextDouble();
                        result = calc.subtract(a, b);
                        System.out.println("Result = " + result);
                        break;

                    case 3:
                        System.out.print("Enter two numbers: ");
                        a = sc.nextDouble();
                        b = sc.nextDouble();
                        result = calc.multiply(a, b);
                        System.out.println("Result = " + result);
                        break;

                    case 4:
                        System.out.print("Enter two numbers: ");
                        a = sc.nextDouble();
                        b = sc.nextDouble();
                        result = calc.divide(a, b);
                        System.out.println("Result = " + result);
                        break;

                    case 5:
                        System.out.print("Enter a number: ");
                        a = sc.nextDouble();
                        result = calc.squareRoot(a);
                        System.out.println("Result = " + result);
                        break;

                    case 6:
                        System.out.print("Enter base and exponent: ");
                        a = sc.nextDouble();
                        b = sc.nextDouble();
                        result = calc.power(a, b);
                        System.out.println("Result = " + result);
                        break;

                    case 7:
                        System.out.print("Enter angle in degrees: ");
                        a = sc.nextDouble();
                        result = calc.sin(a);
                        System.out.println("Result = " + result);
                        break;

                    case 8:
                        System.out.print("Enter angle in degrees: ");
                        a = sc.nextDouble();
                        result = calc.cos(a);
                        System.out.println("Result = " + result);
                        break;

                    case 9:
                        System.out.print("Enter angle in degrees: ");
                        a = sc.nextDouble();
                        result = calc.tan(a);
                        System.out.println("Result = " + result);
                        break;

                    case 10:
                        System.out.print("Enter two numbers: ");        
                        a = sc.nextDouble();
                        b = sc.nextDouble();
                        result = calc.modulus(a, b);
                        System.out.println("Result = " + result);
                        break;

                    case 11:
                        System.out.print("Enter a number: ");
                        n = sc.nextInt();
                        result = calc.factorial(n);
                        System.out.println("Result = " + result);
                        break;

                    case 12:
                        System.out.print("Enter a number: ");
                        a = sc.nextDouble();
                        result = calc.logarithm(a);
                        System.out.println("Result = " + result);
                        break;

                    case 13:
                        System.out.print("Enter a number: ");
                        a = sc.nextDouble();
                        result = calc.naturalLog(a);
                        System.out.println("Result = " + result);
                        break;

                    case 14:
                        System.out.println("1. Degrees");
                        System.out.println("2. Radians");
                        System.out.print("Choose angle mode: ");
                        int mode = sc.nextInt();

                        if (mode == 1) {
                            calc.setAngleMode(true);
                            System.out.println("Angle mode set to Degrees.");
                        } 
                        else if (mode == 2) {
                            calc.setAngleMode(false);
                            System.out.println("Angle mode set to Radians.");
                        } 
                        else {
                            System.out.println("Invalid angle mode!");
                        }
                        break;

                    case 0:
                        System.out.println("Calculator closed.");                   
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }

            } catch (ArithmeticException e) {
                System.out.println("Error: " + e.getMessage());
            }

        } while (choice != 0);

        sc.close();
    }
}
