import java.util.*;
public class stringhw1 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        String[] str=new String[n];
        int tollength=0;
        for(int i=0;i<n;i++){
            str[i]=sc.nextLine();
            tollength+=str[i].length();
        }
      
        System.out.println(tollength);
    }
}
