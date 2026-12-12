package Arrays;
import java.util.*;
public class array {
    public static void main(String[] args){
        int marks[] = new int[50];
        Scanner sc = new Scanner(System.in);
        marks[0] = sc.nextInt();//physics
        marks[1] = sc.nextInt();//chemistry
        marks[2] = sc.nextInt();//maths
            sc.close();
        System.out.println("Physics: " + marks[0]);
        System.out.println("Chemistry: " + marks[1]);
        System.out.println("Maths: " + marks[2]);

        marks[0] = 100;
        System.out.println("Physics: " + marks[0]);
        }
    }