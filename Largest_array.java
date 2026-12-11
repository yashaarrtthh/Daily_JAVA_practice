import java.util.*;

public class Largest_array {
    public static void main(String[] args){
        int marks[] = {97, 99, 97, 1000};
        int largest_num = Integer.MIN_VALUE ;
        for(int i =0; i<marks.length; i++){
            if(marks[i]>largest_num){
                largest_num = marks[i];
            }
        }
        System.out.println("The largest Number in the array is: " + largest_num);
    }
}
