import java.util.Scanner;
public class functionbasic {
    public static void printHelloworld(){
        System.out.println("Hello world");
        System.out.println("Hello world");
        System.out.println("Hello world");
        return;


    }
    public static int calculateSum(int m, int n){ //parametrs or formal para meter are n&m
       
        int sum=m+n;
        return sum;


    }
     public static void main(String[] args) {
         Scanner sc=new Scanner(System.in);
        System.out.print("enter first number ");
        int a=sc.nextInt();
        System.out.print("Enter second number ");
        int b=sc.nextInt();
        int sum = calculateSum(a, b); // arguments or actual parameter are a&b
        System.out.println("sum is : " + sum);
        


        
     }
    
}
