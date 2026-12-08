import java.util.*;
public class fun7 {
    public static void fact(int n){
        int factorial=1;
        if(n<0){
            System.out.println("invalid");
        }
        for(int i=1;i<=n;i++){
            factorial=factorial*i;
        }
        System.out.println(factorial);
        
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        fact(n);
    }
}
