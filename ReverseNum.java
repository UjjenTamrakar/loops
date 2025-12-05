import java.util.Scanner;

public class ReverseNum{
    public static void main(String[] args){
        Scanner scan = new Scanner(System.in);
        System.out.println("Enter a number");
        int a = scan.nextInt();
        
        int reverse=0;
        while(a>0){
            reverse= reverse * 10 + a % 10;
            a/= 10;
        }
        System.out.println("Reverse number is : " + reverse);
    }
}