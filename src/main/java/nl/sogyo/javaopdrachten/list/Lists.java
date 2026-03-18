import java.util.Arrays;

public class Lists{
    public static void main(String[] args) {
        
        ListObj list = new ListObj();
        int[] array = list.create();

        // Question 1
        list.print(array);                                      // print unsorted array
        list.sort(array);                                       // sort array
        list.print(array);                                      // print unsorted array
    }
}
    
class ListObj{                                                  // list class
    public int[] create(){
        int[] arr = new int[10];                                // decl. array
        for (int i = 0; i < arr.length; i++) {                  // loop over array
            arr[i] = (int) (Math.random() * 100);               // create random entries
        }
        return arr;
    }

    int[] sort(int[] arr){                                      // sort method
        for (int i = 0; i < arr.length - 1; i++) {              // loop through array
            for (int j = 0; j < arr.length - i - 1; j++) {      // loop through unsorted part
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