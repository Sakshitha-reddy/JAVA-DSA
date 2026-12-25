import java.util.*;
public class stringBuilder {
    public static void main(String[] args){
        StringBuilder sb=new StringBuilder("Tony");
        System.out.println(sb);
        System.out.println(sb.charAt(0));
        //set char
        sb.setCharAt(0,'P');
        System.out.println(sb);
        //insert
        sb.insert(0,'S');
        System.out.println(sb);
        //delete
        sb.delete(0,1);
        System.out.println(sb);
        //append
        sb.append("e");
        System.out.println(sb);
        //length
        System.out.println(sb.length());
    }
}
