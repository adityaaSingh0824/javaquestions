import java.util.Scanner;
public class productUsingFunction {
    public static int multiply() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = sc.nextInt();
        System.out.print("Enter second number: ");
        int b = sc.nextInt();
        int product = a * b;
        return product;
    }
    public static void main(String[] args) {
        int result = multiply();
        System.out.println("Product = " + result);
    }
}
