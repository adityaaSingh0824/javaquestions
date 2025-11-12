import java.util.Scanner;

import javax.sound.sampled.SourceDataLine;
public class tillMultipleOf10 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        do{
            System.out.print("enter your number: ");
            int n=sc.nextInt();
            if(n%10==0){
                break;
            }
            System.out.println(n);
        }while(true);
        System.out.println("yup");
    }
}
