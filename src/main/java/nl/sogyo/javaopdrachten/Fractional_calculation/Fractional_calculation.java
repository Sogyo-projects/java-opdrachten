package nl.sogyo.javaopdrachten.Fractional_calculation;

public class Fractional_calculation {
    
    public static void main(String[] args){

        Fraction frac = new Fraction(Integer.parseInt(args[0]), Integer.parseInt(args[1]));
        frac.printFrac();
        System.out.println("Decimal notation: " + frac.toDecimalNotation());
        System.out.println("String notation: " + frac.toStringNotation());
        frac = frac.add(frac);
        frac = frac.add((new Fraction(3,5)));
        frac = frac.subtract(5);
        frac = frac.subtract(new Fraction(4,2));
        frac.printFrac();
        frac = frac.multiply(2);
        frac = frac.multiply(new Fraction(-2,3));
        frac.printFrac();

        Fraction frac2 = ((new Fraction(3,4)).multiply(new Fraction(2,5))).printFrac();;
    }
}

class Fraction{
    private final int numerator;
    private final int denominator;

    Fraction(int num, int denom){
        this.numerator = num;
        this.denominator = denom;
    }

    void printFrac(){System.out.println("Fraction: " + numerator + "/" + denominator);}

    double toDecimalNotation(){return (double) numerator / denominator;}
    String toStringNotation(){return String.format("%d/%d", numerator, denominator);}
    
    int findGCD(int a,int b){
        if (b==0){
            return a;
        } else{
            return findGCD(b,a%b);
        }
    }

    Fraction add(int number){
        return new Fraction((numerator+number*denominator), denominator);}

    Fraction add(Fraction fraction){
        int new_num = (numerator*fraction.getDenom() + fraction.getNum()*denominator);
        int c_denom = denominator*fraction.getDenom();
        int gcd = findGCD(new_num, c_denom);

        return new Fraction(new_num/gcd, c_denom/gcd);}

    Fraction subtract(int number){return new Fraction(numerator-number*denominator,denominator);}
    Fraction subtract(Fraction fraction){
        int new_num = (numerator*fraction.getDenom() - fraction.getNum()*denominator);
        int c_denom = denominator*fraction.getDenom();
        int gcd = findGCD(new_num, c_denom);
        return new Fraction(new_num/gcd, c_denom/gcd);
    }

    Fraction multiply(int number){return new Fraction(numerator*number,denominator);}
    Fraction multiply(Fraction fraction){return new Fraction(numerator*fraction.getNum(),denominator*fraction.getDenom());}

    // Getters
    int getNum(){return numerator;}
    int getDenom(){return denominator;}
}
