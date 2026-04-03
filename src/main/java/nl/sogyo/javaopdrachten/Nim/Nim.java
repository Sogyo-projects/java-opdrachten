package nl.sogyo.javaopdrachten.Nim;

import java.util.Map;
import java.util.Scanner;
import java.util.function.Predicate;

import static java.util.Map.entry;

public class Nim {
    public static void main(String[] args) {
        // To do

        NimGame game = new NimGame();
        game.play();
    }
}

class NimGame {
    private int state;
    HumanPlayer p1 = new HumanPlayer();
    Player p2;
    int winner = 1;

    NimGame() {
        System.out.print("Welcome to Nim. Are you playing alone? (y/n): ");
        boolean isSoloGame = p1.askBoolean();

        if (isSoloGame) {
            System.out.println("You will be playing against a Computer.");
            p2 = new ComputerPlayer();
        } else {
            System.out.println("Two players can play via the CLI.");
            p2 = new HumanPlayer();
        }
    }

    private boolean isValidMove(int move) {
        return (move <= state && move <= 4 && move >= 1);
    }

    void updateState(int move) {
        state -= move;
    }

    void printState() {
        System.out.println("There are " + state + " matches.");
    }

    boolean play() {
        state = 11;

        while (state > 0) {
            printState();
            updateState(p1.getMove(state, this::isValidMove));

            if (state == 0) {
                winner = 2;
                break;
            }

            printState();
            updateState(p2.getMove(state, this::isValidMove));

            if (state == 0) {
                winner = 1;
                break;
            }
        }

        System.out.println("Game's over.");
        System.out.println("Player " + winner + " won!");

        System.out.println();
        System.out.print("Do you want to play again? (y/n): ");
        if (p1.askBoolean()) { return play(); }
        else {return true;}
    }
}

interface Player {
    int getMove(int state, Predicate<Integer> validator);
    void printStatement(int state);
}

class HumanPlayer implements Player {
    Scanner scanner = new Scanner(System.in);

    public int getMove(int state, Predicate<Integer> validator) {
        printStatement(state);
        String move = scanner.nextLine();

        try {
            int move_int = Integer.parseInt(move);
            if (validator.test(move_int)) {
                return move_int;
            } else {
                System.out.println("Invalid move! You must take between 1 and 4 matches (and no more than there are left).");
                return getMove(state, validator); }
        } catch (NumberFormatException e) {
            System.out.print("Invalid input. Please provide a number as input: ");
            return getMove(state, validator);
        }
    }

    public void printStatement(int state) {
        System.out.print("How many do you want to take? ");
    }

    boolean askBoolean() {
        String input = scanner.nextLine();
        switch (input) {
            case "y":
                return true;
            case "n":
                return false;
            default:
                System.out.print("Please provide valid input (y/n): ");
                return askBoolean();
        }
    }
}

class ComputerPlayer implements Player {
    private final Map<Integer, Integer> moveList = Map.ofEntries(
            entry(11, 1),
            entry(10, 4),
            entry(9, 3),
            entry(8, 2),
            entry(7, 1),
            entry(6, 1),
            entry(5, 4),
            entry(4, 3),
            entry(3, 2),
            entry(2, 1),
            entry(1, 1)
    );

    public int getMove(int state, Predicate<Integer> validator) {
        printStatement(state);
        return moveList.get(state);
    }

    public void printStatement(int state) {
        System.out.println("Computer takes " + moveList.get(state) + " matches.");
    }
}
