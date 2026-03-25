import java.time.LocalDate;
import java.util.stream.Collectors;
import java.util.Arrays;
import java.time.Month;
import java.time.DayOfWeek;

public class Quote {
    public static void main(String[] args) {
        Day day = new Day();
        Quotes quotes = new Quotes();

        quotes.pick(day.frac());
        quotes.format();
        quotes.show(day.dayOfWeek(), day.dayOfMonth(), day.month());
    }
}

class Day{
    private LocalDate localdate = LocalDate.now();
    private int doty = (localdate.getDayOfYear());

    public DayOfWeek dayOfWeek(){return localdate.getDayOfWeek();}
    public int dayOfMonth(){return localdate.getDayOfMonth();}
    
    public Month month(){return localdate.getMonth();}
    
    public int frac(){
        return (doty%6);
    }
}

class Quotes{
    static private String[][] quotes = {
        {"galileo", "eppur si muove"},
        {"archimedes", "eureka!"},
        {"erasmus", "in regione caecorum rex est luscus"},
        {"socrates", "I know nothing except the fact of my ignorance"},
        {"rené descartes", "cogito, ergo sum"},
        {"sir isaac newton", "if I have seen further it is by standing on the shoulders of giants"}
    };
    private String[] quote;

    public void pick(int num){
        quote = quotes[num];
        return;
    }

    void format(){
        String author = quote[0];
        String saying = quote[1];
        char lastChar = saying.charAt(saying.length() - 1);

        author = Arrays.stream(author.split(" ")).map(word -> word.isEmpty() ? word : Character.toUpperCase(word.charAt(0)) + word.substring(1)).collect(Collectors.joining(" "));
        
        if (lastChar != '.' && lastChar != '?' && lastChar != '!'){
            saying += ".";
        }
        saying = Character.toUpperCase(saying.charAt(0)) + saying.substring(1);

        quote[0] = author;
        quote[1] = saying;
        return;
    }

    void show(DayOfWeek dow, int dom, Month month){
        String i;
        if (dom == 1){
            i = "st";
        } else if (dom == 2){i="nd";}
        else if (dom == 3){i="rd";}
        else {i="th";}

        System.out.println("Quote for " + dow + " the " + dom + i + " of " + month + ":");
        System.out.println("\"" + quote[1] + "\" -- " + quote[0]);
    }
}

