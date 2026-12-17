import java.util.*;
public class stringhw3 {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        String str=sc.nextLine();
        String result="";
        for(int i=0;i<str.length();i++){
            // if(str.charAt(i)=='e'){     //type 1
            //     result+='i';
            // }else{
            //     result+=str.charAt(i);
            // }
            result=str.replace('e','i');//type 2
        }
        System.out.print(result);
    }
}
