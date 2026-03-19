import java.util.Arrays;
import java.util.ArrayList;


public class Lists{
    public static void main(String[] args) {
        
        ListObj list = new ListObj();
        list.create();

        // Question 1
        list.print(list.array);                                 // print unsorted array
        
        // Question 2
        list.sort(list.array);                                  // sort array
        list.print(list.array[list.array.length-1]);            // print sorted array

        // Question 3
    }
}
    
class ListObj{                                                  // list class
    public void create(){
        public int[] array = {};                                // decl. array
        for (int i = 0; i < array.length; i++) {                // loop over array
            array[i] = (int) (Math.random() * 100);             // create random entries
        }
        return;
    }

    int[] sort(int[] arr){                                      // sort method
        for (int i = 0; i < arr.length - 1; i++) {              
            for (int j = 0; j < arr.length - i - 1; j++) {      
                if (arr[j] > arr[j + 1]) {                      // compare adjacent elements
                    int temp = arr[j];                          // swap if out of order
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        return arr;
    }

    void print(int[] list){
        System.out.println(Arrays.toString(list));               // print str array from ints
    }
}