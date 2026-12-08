import java.util.*;
public class fun15 {
    public static void eligibleOrNot(int n){
        if(n>=18){
            System.out.println("yes");
        }else{
            System.out.println("no");
        }
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        eligibleOrNot(n);
    }
}
