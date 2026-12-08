import java.util.*;
public class fun9 {
    public static void table(int n){
        for(int i=0;i<=10;i++){
            System.out.println(n*i);
        }
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        table(n);
    }
}
