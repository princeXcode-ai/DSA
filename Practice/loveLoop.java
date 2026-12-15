import java.util.Scanner;

public class loveLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Write Here for your love:- ");
        String p = sc.nextLine();
        int n = p.length();

        for(int i=0; i<n;i++){
            if(p.charAt(i)==' '){
                continue;
            }
            else{
                for(int j =0; j<=i; j++){
                    System.out.print(p.charAt(j));
                }
                System.out.println();
            }
        }
    }
}
