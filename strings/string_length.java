import java.util.*;
public class string_length {
    public static void main(String[] args){
        String lastName="sakshitha reddy";
        System.out.println(lastName.length());

        //charAt-->to print numbers or letters in a string one by one
        for(int i=0;i<lastName.length();i++){
            System.out.println(lastName.charAt(i));
        }
    }
}
