
import java.util.Scanner;

public class PalindromeNo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number:- ");
        int n = sc.nextInt();
        int p = n;
        int rev =0;

        while(p!=0){
            rev= rev*10;
            rev+= p%10;
            p/=10;
        }
        if(rev==n){
            System.out.println("Given number is palindrome");
        }
        else System.out.println("not a palindrome");
    }
}
