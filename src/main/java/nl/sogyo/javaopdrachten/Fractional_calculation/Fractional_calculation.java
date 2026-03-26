package nl.sogyo.javaopdrachten.Fractional_calculation;

public class Fractional_calculation {
    
    public static void main(String[] args){
        if (args.length%2 != 0){
            throw new IllegalArgumentException("Illegal number of arguments. Provide a multiple of two (a numerator and a denominator)");
        }

        //int i = args/2;
        for (int i = 0; i < args.length/2; i++){
            test(new String[]{args[i], args[i+1]});
        }
        
    }

    static void test(String[] args){
        Fraction frac = new Fraction(Integer.parseInt(args[0]), Integer.parseInt(args[1]));
        
        // Prints
        System.out.println();
        System.out.println("    Fraction before arithmetic operations:");
        System.out.println("    String notation:    " + frac.toStringNotation());
        System.out.println("    Decimal notation:   " + frac.toDecimalNotation());
        
        // Arithmetic operations
        frac = frac.add(3);
        frac = frac.add((new Fraction(3,5)));
        
        frac = frac.subtract(5);
        frac = frac.subtract(new Fraction(4,2));
        
        frac = frac.multiply(2);
        frac = frac.multiply(new Fraction(-2,3));
        
        frac = frac.divide(1);
        frac = frac.divide(new Fraction(5,1));
        
        // Prints
        System.out.println();
        System.out.println("    Fraction after arithmetic operations:");
        System.out.println("    String notation:    " + frac.toStringNotation());
        System.out.println("    Decimal notation:   " + frac.toDecimalNotation());
        System.out.println();
    }
}

class Fraction{
    private final int numerator;
    private final int denominator;

    // Constructor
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

    // Notations
    double toDecimalNotation(){return (double) numerator / denominator;}
    String toStringNotation(){return String.format("%d/%d", numerator, denominator);}
    
    // Auxiliary function
    int findGCD(int a,int b){
        a = Math.abs(a);
        b = Math.abs(b);
        
        if (b==0){
            return a;
        } else{
            return findGCD(b,a%b);
        }
    }

    // Arithmetic operation functions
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
    //


    // Getters
    int getNum(){return numerator;}
    int getDenom(){return denominator;}
}
