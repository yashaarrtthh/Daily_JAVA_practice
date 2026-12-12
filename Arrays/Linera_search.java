package Arrays;
public class Linera_search {
    public static int linearSearch(int numbers[] , int key){
        
        for(int i=0; i<numbers.length; i++){
            if(numbers[i] == key){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args){
        int numbers[]= {2, 45, 56, 13, 10, 100, 987};
        int key = 10;

        int index = linearSearch(numbers , key);
        if(index == -1){
            System.out.println("NOT FOUND");
        }
        else{
            System.out.println("The key is at index : " + index);
        }
    }
}
