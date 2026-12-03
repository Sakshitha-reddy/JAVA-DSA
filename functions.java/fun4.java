import java.util.*;
public class fun4 {
    public static void fac_num(int n){
        if(n<0){
            System.out.println("Invalid input");
            return;
        }
        
        int fact=1;
        for(int i=n;i>=1;i--){
            fact=fact*i;
        }
        System.out.println(fact);
        
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        fac_num(n);
    }
}
