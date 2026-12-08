import java.util.*;
public class fun16 {
    public static void infiniteLoop(int n){
        do{
           System.out.println("hi");
        }while(n>0);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        infiniteLoop(n);
    }
}


// class Main {
//     public static void main(String[] args) {

//         do {
//             System.out.println("Hello");

//         } while (true);

//     }
// }