package nl.sogyo.javaopdrachten.Roborally;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;

public class Roborally {
    public static void main(String[] args){
            
            //Stukje testing
            Robot myFirstRobot = new Robot(0, 1, "East");
            myFirstRobot.printState();
            myFirstRobot.forward(3);
            myFirstRobot.forward();
            myFirstRobot.backward(1);
            myFirstRobot.turnLeft();
            myFirstRobot.forward(2);
            myFirstRobot.turnRight();
            myFirstRobot.turnRight();
            myFirstRobot.turnRight();
            myFirstRobot.backward(2);

            myFirstRobot.print_list();
            myFirstRobot.execute();
            myFirstRobot.printState();
            Robot mySecondRobot = new Robot(1, 0, "West");
            // Einde testing
    }
}

class Robot{
    private static ArrayList<String> directions = new ArrayList<String>(Arrays.asList("NORTH", "EAST", "SOUTH", "WEST"));
    private int[][] movement = {
        {1,1},
        {0,1},
        {1,-1},
        {0,-1}
    };
    private ArrayList<List<Integer>> move_list = new ArrayList<>(); // Will use 0 for turn left, 1 for turn right, 2 for forward and 3 for backward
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
        ArrayList<Integer> move = new ArrayList<>();
        move.add(0);
        move_list.add(move);
    }

    void turnRight(){
        ArrayList<Integer> move = new ArrayList<>();
        move.add(1);
        move_list.add(move);
    }

    void forward(int... spd){
        int speed;

        if (spd.length == 0){
            speed = 1;
        } 
        else{
            if (spd[0] > 3 || spd[0] < 1){
            System.out.println("Invalid speed given. Must be between 1 and 3. Using speed 1.");
            speed = 1;
            }
            speed = spd[0];
        }
        
        ArrayList<Integer> move = new ArrayList<>();
        move.add(2);
        move.add(speed);
        move_list.add(move);
    }

    void backward(int... spd){
        int speed;

        if (spd.length == 0){
            speed = 1;
        } 
        if (spd[0] > 3 || spd[0] < 1){
            System.out.println("Invalid speed given. Must be between 1 and 3. Using speed 1.");
            speed = 1;
        }
        else{
            speed = spd[0];
        }

        ArrayList<Integer> move = new ArrayList<>();
        move.add(3);
        move.add(speed);
        move_list.add(move);
    }

    void print_list(){
        System.out.println(move_list);
    }
    
    void execute(){
        for (List<Integer> a:move_list){
            if (a.get(0) == 0){                                             // case 0: turn left
                int temp = directions.indexOf(facing);
                if (temp == 0){
                    facing = directions.get(3);
                }
                else{
                    facing = directions.get(temp-1);    
                }
            }
            if (a.get(0) == 1){                                             // case 1: turn right
                int temp = directions.indexOf(facing);
                if (temp == 3){
                    facing = directions.get(0);
                }
                else{
                    facing = directions.get(temp+1);    
                }
            }
            if (a.get(0) == 2){                                             // case 2: forward
                int temp = directions.indexOf(facing);                      // direction determines movement operation
                position[movement[temp][0]] += a.get(1)*movement[temp][1];
            }
            if (a.get(0) == 3){                                             // case 3: backward
                int temp = directions.indexOf(facing);                      // direction determines movement operation
                position[movement[temp][0]] -= a.get(1)*movement[temp][1];
            }
        }
    }
}
