import java.util.*;
public class string_length {
    public static void main(String[] args){
        String lastName="sakshitha reddy";
        System.out.println(lastName.length());

        //charAt-->to print numbers or letters in a string one by one
        for(int i=0;i<lastName.length();i++){
            System.out.println(lastName.charAt(i));
        }
        //to compare strings
    //s1>s2: return +ve value
    //s1==s2 return 0 value
    //s1<s2  return -ve value

    String name1="sakshi";
    String name2="sakshi";
    if(name1.compareTo(name2)==0){
        System.out.println("equal");
    }else{
        System.out.println("not equal");
    }
    //substring

    String sentence="My name is tony";
    String name=sentence.substring(11,sentence.length());
    System.out.println(name);
    }
}
