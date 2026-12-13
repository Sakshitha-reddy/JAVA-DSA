import java.util.*;
public class arrayshw2 {
   public static void main(String[] args){
    Scanner sc=new Scanner(System.in);
    int size=sc.nextInt();
    int[] numbers=new int[size];
    for(int i=0;i<size;i++){
        numbers[i]=sc.nextInt();
    }
    int min=Integer.MAX_VALUE;
    int max=Integer.MIN_VALUE;
    for(int i=0;i<numbers.length;i++){
        if(numbers[i]>max){
            max=numbers[i];
        }
        if(numbers[i]<min){
            min=numbers[i];
        }
    }
    System.out.println("max is "+max);
    System.out.println("min is "+min);
   } 
}
