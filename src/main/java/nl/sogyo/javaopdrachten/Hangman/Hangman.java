import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Scanner;
import java.util.ArrayList;

public class Hangman{

    public static void main(String[] args){
        Game game = new Game();

        game.initialize();
        game.start();        
    }
}

class Game{
    private int count = 1;
    private ArrayList<Character> grid = new ArrayList<Character>();
    private String wordbank;
    private String[] words = {"test","test"};
    private String word;                                                         // Default placeholder values for initialization
    private Scanner scanner = new Scanner(System.in);
    private char guess = '_';
    private boolean win = false;  

    void initialize(){
        try{
            wordbank = Files.readString(Paths.get("Hangman_wordbank.csv"));     // Need to catch possible IOException
            words = wordbank.split(",");
        } catch (IOException e){
            System.err.println("Error reading the wordbank");
        }

        int i = (int) (Math.random() * words.length);                            // Guess index needs to be in valid range
        word = words[i];
        for (int ii = 0; ii < word.length(); ii++){
            grid.add('_');
        }     

        System.out.println("Welcome to Hangman. You can make new guesses until 10 wrong guesses are made. Then, the man will be hung.");
        print_grid();
    }

    void start(){
        while (count < 11 && win != true){
            turn();
        }
        finish (win);
    }

    void turn(){
        System.out.print((11-count) + " guesses left. ");
        guess = input();
        process_input(guess);
    }

    void process_input(char x){
        boolean found = false;

        for (int i = 0; i < word.length(); i ++){
            if (word.charAt(i) == x){
                grid.set(i,x);
                found = true;
            }
        }
        if (found != true){
            count += 1;
        }
        if (grid.indexOf('_') == -1){
            win = true;
        }
        print_grid();
    }

    void print_grid(){
        for (int i = 0; i < word.length(); i ++){
            System.out.print(grid.get(i) + " ");
        }
        System.out.println();
    }

    char input(){
        System.out.print("Enter a letter: ");
        guess = scanner.nextLine().charAt(0);
        return guess;
    }

    void finish(boolean w){
        scanner.close();
        if (w == true){
            System.out.println("You won!");
        } else{
            System.out.println("You lost!");
        }
        
    }
}