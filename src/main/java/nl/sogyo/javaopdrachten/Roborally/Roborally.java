package nl.sogyo.javaopdrachten.Roborally;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;

public class Roborally {
    public static void main(String[] args){
        test();
    }

    static void test(){             // Stukje testing
        Robot myFirstRobot = new Robot(1,0, 1, "East");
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
        myFirstRobot.turnLeft();
        myFirstRobot.turnRight();
        myFirstRobot.execute();
        myFirstRobot.printState();
        
        Robot mySecondRobot = new Robot(2, 1, 0, "West");
        mySecondRobot.printState();
        mySecondRobot.turnLeft();
        mySecondRobot.turnLeft();
        mySecondRobot.turnLeft();
        mySecondRobot.backward(2);
        mySecondRobot.backward(2);
        mySecondRobot.turnRight();
        mySecondRobot.forward(3);
        mySecondRobot.forward(3);
        mySecondRobot.forward(3);
        mySecondRobot.forward(3);
        mySecondRobot.execute();
        mySecondRobot.printState();
    }
}

class Robot{
    private static ArrayList<String> directions = new ArrayList<String>(Arrays.asList("NORTH", "EAST", "SOUTH", "WEST"));       // Correspond to 0,1,2,3 resp.
    private int[][][] moves = {             // possible moves.
        {{3},{0},{1},{2}},                  // new states after t.l.
        {{1},{2},{3},{0}},                  // new states after t.r.
        {{1,1},{0,1},{1,-1},{0,-1}},        // pairs of to be updated coordinate and delta
        {{1,-1},{0,-1},{1,1},{0,1}}         // pairs of to be updated coordinate and delta
    };
    private ArrayList<List<Integer>> move_list = new ArrayList<>(); // Will use 0 for turn left, 1 for turn right, 2 for forward and 3 for backward
    private int[] position;
    private String facing;
    private int id;

    Robot(int id, int x, int y, String fcng){
        this.position = new int[] {x,y};
        this.facing = fcng.toUpperCase();
        this.id = id;
    }

    void printState(){
        System.out.println("Robot: " + id + " | Position: " + Arrays.toString(position) + " | Facing: " + facing);
    }

    void printList(){
        System.out.println(move_list);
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
    
    void execute(){
        for (List<Integer> a:move_list){
            int new_state;
            int i_fcng = directions.indexOf(facing);                            // convert current facing to 0/1/2/3

            if (a.size()==1){                                                   // this is a turn right or left
                new_state = moves[a.get(0)][i_fcng][0];
                facing = directions.get(new_state);
            }
            else{                                                               // this is a forward or backward
                int pos_updt = moves[a.get(0)][i_fcng][0];
                position[pos_updt] += a.get(1)*moves[a.get(0)][i_fcng][1];
            }
        }
    }
}

