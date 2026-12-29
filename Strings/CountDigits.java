import java.util.Scanner;

public class CountDigits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter any number:- ");
        int n = sc.nextInt();

        // String s ="";
        // s+=n;

        // int p = s.length();
        String s = Integer.toString(n);
        System.out.print("No of digits :- ");
        System.out.println(s.length());

    }
}
