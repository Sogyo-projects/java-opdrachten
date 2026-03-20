import java.util.Arrays;
import java.util.ArrayList;

public class Lists{
    public static void main(String[] args) {
        System.out.println("Lists.");
        ListObj list = new ListObj();
    
        // Q1
        int[] array = list.create();
        System.out.println("Q1.     Initialized array: " + Arrays.toString(array));                                 

        // Q2
        int[] array_sorted = list.sort(array);                                  
        System.out.println("Q2.     Highest value: " + array_sorted[array.length-1]);

        // Q3
        System.out.println("Q3.     Sum of lowest two values: " + (array_sorted[0]+array_sorted[1]));

        // Q4
        ArrayList<Integer> even = list.filter(array_sorted,2);
        System.out.println("Q4.     Even numbers: " + even);

        // Q5
        System.out.println("Q5.");
        ArrayList<Integer> l5_1 = list.filter(array_sorted, 2);
        System.out.println("        Dividable by 2: " + l5_1);
        ArrayList<Integer> l5_2 = list.filter(array_sorted, 3);
        System.out.println("        Dividable by 3: " + l5_2);
        ArrayList<Integer> l5_3 = list.filter(array_sorted, 5);
        System.out.println("        Dividable by 5: " + l5_3);
        
        
        ArrayList<Integer> l5_4 = list.filter(array_sorted, 1);
        l5_4 = list.subtract(l5_4, l5_1);
        l5_4 = list.subtract(l5_4, l5_2);
        l5_4 = list.subtract(l5_4, l5_3);
        System.out.println("        Remaining numbers: " + l5_4);
        
        // Q6
        System.out.println("        Bubblesorted array: " + Arrays.toString(array));
    }
}

class ListObj{                                                  
    private int[] array = new int[10];
    
    int[] create(){
        for (int i = 0; i < array.length; i++) {                
            array[i] = (int) (Math.random() * 100);                 // create random entries
        }
        return array;
    }

    int[] sort(int[] arr){                                                   // bubblesort
        for (int i = 0; i < arr.length - 1; i++) {              
            for (int j = 0; j < arr.length - i - 1; j++) {      
                if (arr[j] > arr[j + 1]) {                      // compare adjacent elements
                    int temp = arr[j];                            // swap if out of order
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        return arr;
    }

    ArrayList<Integer> filter(int[] arr, int c){                  // input: to be examined array and divider
        ArrayList<Integer> temp = new ArrayList<Integer>();
        for (int i = 0; i < arr.length; i++){
            if (arr[i] % c == 0){
                temp.add(arr[i]);
            }
        }
        return temp;
    }

    ArrayList<Integer> subtract(ArrayList<Integer> arr, ArrayList<Integer> list){           // input: to be modified array, to be subtracted list
        ArrayList<Integer> temp = new ArrayList<Integer>();
        for (int i = 0; i < arr.size(); i++){
            temp.add(arr.get(i));
            for (int ii = 0; ii < list.size(); ii++){
                if (list.get(ii) == arr.get(i)){
                    temp.remove(arr.get(i));
                }
            }
        }
        return temp;
    }
}