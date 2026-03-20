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
    private char guess;
    private boolean win = false;
    private ArrayList<Character> missed_ch = new ArrayList<Character>();  

    void initialize(){
        try{
            wordbank = Files.readString(Paths.get("Hangman_wordbank.csv"));     // Need to catch possible IOException
            words = (wordbank.replace("\n", "")).replace("\r", "").split(",");
        } catch (IOException e){
            System.err.println("Error reading the wordbank. Exiting.");
            System.exit(1);
        }

        int i = (int) (Math.random() * words.length);                            // Guess index needs to be in valid range
        word = words[i].toUpperCase().trim();
        for (int ii = 0; ii < word.length(); ii++){
            grid.add('_');
        }     

        System.out.println("Welcome to Hangman. You can make new guesses until 10 wrong guesses are made. Then, the man will be hung.");
        print_grid();
    }

    void start(){
        while (count < 11 && !win){
            turn();
        }
        finish();
    }

    void turn(){
        System.out.println((11-count) + " guesses left. Missed letters: " + missed_ch);
        guess = input();
        process_input(guess);
        print_hangman(count);
        print_grid();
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
            missed_ch.add(x);
        }
        if (grid.indexOf('_') == -1){
            win = true;
        }
    }

    void print_grid(){
        System.out.println();
        System.out.print("              ");
        for (int i = 0; i < word.length(); i ++){
            System.out.print(grid.get(i) + " ");
        }
        System.out.println();
        System.out.println();
    }

    char input(){
        System.out.print("Enter a letter: ");
        String g = scanner.nextLine().toUpperCase();
        if(g.length() > 1){
            System.out.println("No valid input: more than one character. Try again");
            return input();
        }
        if (g.isEmpty()){
            System.out.println("No input entered. Try again.");
            return input();
        }
        if (!Character.isLetter(g.charAt(0))){
            System.out.println("Please enter a valid letter.");
            return input();
        }
        if (missed_ch.contains(g.charAt(0)) || grid.contains(g.charAt(0))){
            System.out.println("You already made that guess. Try again.");
            return input();
        }
        return g.charAt(0);
    }

    void finish(){
        scanner.close();
        if (win == true){
            System.out.println("You won!");
        } else{
            System.out.println("You lost!");
            System.out.println("The word was: " + word);
        }
    }

    void print_hangman(int c){
    String[] hangman = new String[11];
    hangman[0] =  """
                   
                   
                   
                   
                   
                   
                   """;

    hangman[1] =  """
                   
                   
                   
                   
                   
                   
                   _______
                   """;

    hangman[2] =  """
                   
                   |
                   |
                   |
                   |
                   |
                   |______
                   """;

    hangman[3] =  """
                   _______
                   |     
                   |     
                   |     
                   |     
                   |     
                   |______
                   """;

    hangman[4] =  """
                   _______
                   |     |
                   |     
                   |     
                   |     
                   |     
                   |______
                   """;

    hangman[5] =  """
                   _______
                   |     |
                   |     O
                   |     
                   |     
                   |     
                   |______
                   """;

    hangman[6] =  """
                   _______
                   |     |
                   |     O
                   |     |
                   |     
                   |     
                   |______
                   """;

    hangman[7] =  """
                   _______
                   |     |
                   |     O
                   |    /|
                   |     
                   |     
                   |______
                   """;

    hangman[8] =  """
                   _______
                   |     |
                   |     O
                   |    /|\\
                   |     
                   |     
                   |______
                   """;

    hangman[9] =  """
                   _______
                   |     |
                   |     O
                   |    /|\\
                   |    / 
                   |     
                   |______
                   """;

    hangman[10] = """
                   _______                  _    _  _    _  _   _   _____ 
                   |     |                 | |  | || |  | || \\ | | / ____|
                   |     O                 | |__| || |  | ||  \\| || |  __ 
                   |    /|\\                |  __  || |  | || . ` || | |_ |
                   |    / \\                | |  | || |__| || |\\  || |__| |
                   |                       |_|  |_| \\_____/|_| \\_| \\_____|
                   |______     
                   """;

    System.out.println(hangman[c-1]);
}
}