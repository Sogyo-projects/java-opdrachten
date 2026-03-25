package nl.sogyo.javaopdrachten.Fractional_calculation;

public class Fractional_calculation {
    
    public static void main(String[] args){

        Fractional frac = new Fractional(Integer.parseInt(args[0]), Integer.parseInt(args[1]));
        frac.printFrac();
        double dn = frac.toDecimalNotation();
        System.out.println(dn);
    }
}

class Fractional{
    private int numerator;
    private int denominator;

    Fractional(int num, int denom){
        this.numerator = num;
        this.denominator = denom;
    }

    void printFrac(){System.out.println("Fraction: " + numerator + "/" + denominator);}

    double toDecimalNotation(){
        double dn = numerator;
        dn /= denominator;
        return dn;}

    // Getters
    int getNum(){return numerator;}
    int getDenom(){return denominator;}
}
