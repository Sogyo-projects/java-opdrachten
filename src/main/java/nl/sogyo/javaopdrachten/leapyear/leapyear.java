public class leapyear{
    public static void main(String[] args){ 
        boolean isLeapYear;                                                 // create boolean variable to store result
        user u1 = new user();                                               // create user object
        int year;

        for (String i : args){
            year = Integer.parseInt(i);                                     // convert string to int
            if (year<0){
                System.out.println("Please provide a proper year, no negative year numbers are allowed.");
            }
            else{
                isLeapYear = u1.check(year);                                    // check if input is leapyear
                u1.output(isLeapYear, year);                                    // print output
            }
            
        }   
    }
}

class user{
    public boolean check(int year){
    // Check whether input is leapyear
        if (year % 4 == 0 && year % 100 != 0){                               // ly: div by 4, not 100
            return true;                 
        }
        else if (year % 100 == 0 && year % 400 == 0){
            return true;                                                     // ly: div by 100 and 400
        }
        else{
            return false;                                                    // rest is no ly
        }
    }

    public void output(boolean isLeapYear, int year){
        if (isLeapYear == true){
            System.out.println("The year " + year + " is a leap year.");
        }
        else{
            System.out.println("The year " + year + " is not a leap year.");
        }
    }
}