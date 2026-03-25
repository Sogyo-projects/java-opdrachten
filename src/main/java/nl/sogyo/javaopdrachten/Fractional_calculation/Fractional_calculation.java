package nl.sogyo.javaopdrachten.Fractional_calculation;

public class Fractional_calculation {
    
    public static void main(String[] args){

        Fraction frac = new Fraction(Integer.parseInt(args[0]), Integer.parseInt(args[1]));
        
        
        frac.printFrac();
        System.out.println("Decimal notation: " + frac.toDecimalNotation());
        System.out.println("String notation: " + frac.toStringNotation());
        frac = frac.add(3);
        frac = frac.add((new Fraction(3,5)));
        frac = frac.subtract(5);
        frac = frac.subtract(new Fraction(4,2));
        frac.printFrac();
        frac = frac.multiply(2);
        frac = frac.multiply(new Fraction(-2,3));
        frac.printFrac();
        frac = frac.divide(1);
        frac.printFrac();
        frac = frac.divide(new Fraction(5,1));
        frac.printFrac();
        System.out.println(frac.toDecimalNotation());
    }
}

class Fraction{
    private final int numerator;
    private final int denominator;

    Fraction(int num, int denom){
        if (denom == 0){
            throw new IllegalArgumentException("Denominator can not be 0.");
        }

        if (denom<0){
            num = -num;
            denom = -denom;
        }

        int gcd = findGCD(Math.abs(num), Math.abs(denom));

        this.numerator = num/gcd;
        this.denominator = denom/gcd;
    }

    void printFrac(){System.out.println("Fraction: " + numerator + "/" + denominator);}

    double toDecimalNotation(){return (double) numerator / denominator;}
    String toStringNotation(){return String.format("%d/%d", numerator, denominator);}
    
    int findGCD(int a,int b){
        a = Math.abs(a);
        b = Math.abs(b);
        
        if (b==0){
            return a;
        } else{
            return findGCD(b,a%b);
        }
    }

    Fraction add(int number){return new Fraction((numerator+number*denominator), denominator);}
    Fraction add(Fraction fraction){return new Fraction((numerator*fraction.getDenom() + fraction.getNum()*denominator), denominator*fraction.getDenom());}

    Fraction subtract(int number){return new Fraction(numerator-number*denominator,denominator);}
    Fraction subtract(Fraction fraction){return new Fraction((numerator*fraction.getDenom() - fraction.getNum()*denominator), denominator*fraction.getDenom());}

    Fraction multiply(int number){return new Fraction(numerator*number,denominator);}
    Fraction multiply(Fraction fraction){return new Fraction(numerator*fraction.getNum(),denominator*fraction.getDenom());}

    Fraction divide(int number){
        if (number==0){
            throw new ArithmeticException("Can't divide by 0.");
        }
        return new Fraction(numerator, denominator*number);
    }
    Fraction divide(Fraction fraction){return new Fraction(numerator*fraction.getDenom(),denominator*fraction.getNum());}

    // Getters
    int getNum(){return numerator;}
    int getDenom(){return denominator;}
}
