import java.util.Scanner;

public class PalindromeStr {
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("enter any name:- ");
        String s = sc.nextLine();
        int p = 0;

        int i =0, j= s.length()-1;

        while(i<=j){
            if(s.charAt(i)!=s.charAt(j)){
                p=1;
                break;
            }
            j--;
            i++;
        }
        if(p==0){
            System.out.println(true);

        }
        
        else System.out.println(false);
    }
}
