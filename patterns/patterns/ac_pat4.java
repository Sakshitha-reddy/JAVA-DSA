package patterns;
import java.util.*;
public class ac_pat4 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int m=sc.nextInt();
        for(int i=1;i<=n;i++){
            for(int j=i;j<=n;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}

//for(int i=n;i>=1;i--){
//for(int j=1;j<=i;j++){
//system.out.print("*");
//}
//system.out.println();}       
