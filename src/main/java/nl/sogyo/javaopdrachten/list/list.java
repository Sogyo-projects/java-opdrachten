import java.util.Arrays;

public class list {
    public static void main(String[] args){
        int[] arr = new int[10];                        // decl. array

        for (int i = 0; i < arr.length; i++) {          // loop
            arr[i] = (int) (Math.random() * 100);       // create random entry
        }
                
        System.out.println(Arrays.toString(arr));       // print unsorted array
        
        sort(arr);                                      // sort array
        System.out.println(Arrays.toString(arr));       // print sorted array
    
    


        // 
    }

    
    public static void sort(int[] arr){
        for (int i = 0; i < arr.length - 1; i++) {           // loop through array
            for (int j = 0; j < arr.length - i - 1; j++) {   // loop through unsorted part
                if (arr[j] > arr[j + 1]) {                   // compare adjacent elements
                    int temp = arr[j];                       // swap if out of order
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
}