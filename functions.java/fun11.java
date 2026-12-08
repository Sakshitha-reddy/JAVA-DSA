import java.util.*;
public class fun11 {
    public static int avgNum(int a,int b,int c){
        return((a+b+c)/3);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        System.out.println(avgNum(a,b,c));
        
    }
}
