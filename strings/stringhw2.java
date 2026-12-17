import java.util.*;
public class stringhw2 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)=='@'){
                break;
            }
                System.out.print(str.charAt(i));
            
        }
    }
}
