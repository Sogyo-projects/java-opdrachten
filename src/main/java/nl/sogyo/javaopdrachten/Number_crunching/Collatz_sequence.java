import java.util.ArrayList;

public class Collatz_sequence{
    static int number;
    static int current_num;
    
    public static void main(String[] args){
        number = Integer.parseInt(args[0]);
        current_num = number;

        while (current_num != 1){
            boolean e = check_even(current_num);
            update(e);
            System.out.println(current_num);
        }
    }

    static boolean check_even(int num){
        if (num % 2 == 0){
            return true;
        }
        return false;
    }

    static void update(boolean even){
        if (even == true){
            current_num /= 2;
        }
        else{
            current_num *= 3;
            current_num += 1;
        }
    }
}