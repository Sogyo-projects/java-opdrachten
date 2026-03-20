import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Hangman{

    public static void main(String[] args){
        String wordbank;
        String[] words = {"test","test"};                                       // Default placeholder values for initialization

        try{
            wordbank = Files.readString(Paths.get("Hangman_wordbank.csv"));     // Need to catch possible IOException
            words = wordbank.split(",");
        } catch (IOException e){
            System.err.println("Error reading the wordbank");
        }
        
        
    }
}