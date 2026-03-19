import java.util.Arrays;
import java.util.ArrayList;

public class Lists{
    public static void main(String[] args) {
        ListObj list = new ListObj();
    
        // Q1
        int[] array = list.create();
        System.out.println(array.length);
        System.out.println(Arrays.toString(array));                                 

        // Question 2
        int[] array_sorted = list.sort();                                  
        System.out.println(array_sorted[array.length-1]);

        // Question 3
        System.out.println(array_sorted[0]+array_sorted[1]);

        // Question 4
        ArrayList<Integer> even = list.filter(array,2);
        System.out.println(even);

        // Q5
        ArrayList<Integer> l5_1 = list.filter(array, 2);
        ArrayList<Integer> l5_2 = list.filter(array, 3);
        ArrayList<Integer> l5_3 = list.filter(array, 5);
        
        
        ArrayList<Integer> l5_4 = list.subtract(array, l5_1);
        System.out.println(l5_4);

    
        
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

    int[] sort(){                                                   // bubblesort
        for (int i = 0; i < array.length - 1; i++) {              
            for (int j = 0; j < array.length - i - 1; j++) {      
                if (array[j] > array[j + 1]) {                      // compare adjacent elements
                    int temp = array[j];                            // swap if out of order
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
        return array;
    }

    ArrayList<Integer> filter(int[] arr, int c){                  // input: to be examined array and divider
        ArrayList<Integer> temp = new ArrayList<Integer>();
        for (int i = 0; i < array.length; i++){
            if (array[i] % c == 0){
                temp.add(array[i]);
            }
        }
        return temp;
    }

    ArrayList<Integer> subtract(int[] array, ArrayList<Integer> list){           // input: to be modified array, to be subtracted list
        ArrayList<Integer> temp = new ArrayList<Integer>();
        
        for (int i = 0; i < array.length; i++){
            temp.add(array[i]);
            for (int ii = 0; ii < list.size() -1; ii++){
                if (list.get(ii) == array[i]){
                    temp.remove(array[i]);
                }
            }
        }
        return temp;
    }
}