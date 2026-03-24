package nl.sogyo.javaopdrachten.Roborally;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;

public class Roborally {
    public static void main(String[] args){
        // maak robots aan en doe interessante dingen

        Robot myFirstRobot = new Robot(0, 1, "East");
        
        Robot mySecondRobot = new Robot(1, 0, "West");
    }
}

class Robot{
    private static ArrayList<String> directions = new ArrayList<String>(Arrays.asList("NORTH", "EAST", "SOUTH", "WEST"));
    private static int[][] movements = {
        {1,1},
        {0,1},
        {1,-1},
        {0,-1}}
    private int[] position;
    private String facing;

    Robot(int x, int y, String fcng){
        this.position = new int[] {x,y};
        this.facing = fcng.toUpperCase();
    }

    void printState(){
        System.out.println("Position: " + Arrays.toString(position) + " | Facing: " + facing);
    }

    void turnLeft(){
        int temp = directions.indexOf(facing);
        if (temp == 0){
            facing = directions.get(3);
        }
        else{
            facing = directions.get(temp-1);    
        }
    }

    void turnRight(){
        int temp = directions.indexOf(facing);
        if (temp == 3){
            facing = directions.get(0);
        }
        else{
            facing = directions.get(temp+1);    
        }
    }

    void forward(){

    }
}
