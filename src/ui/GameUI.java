package ui;


import model.Fort;
import model.Game;
import model.Move;

import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

/*
 * UI to allow user to play a 10 by 10 water fight game. takes use inputs and communicates with game class
 * */
public class GameUI {
    private Scanner scanner;
    private Game game;

    public void start(String[] args) {
        scanner = new Scanner(System.in);

        int numOpponents = 0;
        boolean cheat = false;
        if (args.length == 0) {
            numOpponents = 5;
        } else if (args.length == 1) {
            numOpponents = Integer.parseInt(args[0]);
        } else if (args.length == 2 && args[1].equals("--cheat")) {
            numOpponents = Integer.parseInt(args[0]);
            cheat = true;
        } else {
            System.out.println("Wrong number of arguments. Aborting");
            return;
        }

        try {
            game = new Game(numOpponents);
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
            System.exit(1);
        }

        if (cheat) {
            displayTruthBoard();
            displayOpponentPoints();
            System.out.println("(Lower case fort letters are where you shot.)");
            System.out.println();
            System.out.println();
        }

        displayStartingGameWithNForts(numOpponents);
        displayWelcomeMessages();

        while (!game.isGameOver()) {
            displayFogBoard();
            displayOpponentPoints();
            askForMove();

            game.opponentsShoot();
            displayOpponentHits();
        }
        displayGameEndMessage();
        scanner.close();
    }


    private void displayWelcomeMessages() {
        System.out.println("------------------------\n" +
                "Welcome to Fort Defense!\n" +
                "by Grantley Kuo\n" +
                "------------------------");
        System.out.println();
    }

    private void displayStartingGameWithNForts(int n) {
        System.out.println("Starting game with " + n + " forts.");
    }

    private void displayTruthBoard() {
        System.out.println("Game Board:");
        System.out.println(game.getBoard().getTruthBoard());
    }

    private void displayFogBoard() {
        System.out.println("Game Board:");
        System.out.println(game.getBoard().getPlayerBoard());
    }

    private void displayOpponentPoints() {
        System.out.println("Opponent Points:" + game.getOpponentScore() + " / 2500.");
    }

    private void displayOpponentHits() {
        List<Fort> fortsAlive = game
                .getOpponentForts()
                .stream()
                .filter(fort -> !fort.isDestroyed())
                .collect(Collectors.toList());

        int fortNum = fortsAlive.size();

        IntStream.range(0, fortsAlive.size()).forEach(i -> {
            Fort f = fortsAlive.get(i);
            int pointDeduction = f.getDamagePoints();
            System.out.println("Opponent #" + (i + 1) + " of " + fortNum + " shot you for " + pointDeduction + " points!");
        });


        System.out.println();


    }

    private void askForMove() {
        Move move;
        while (true) {
            System.out.print("Enter your move: ");
            String input = scanner.nextLine().trim();
            if (input.isEmpty() || input.length() > 3 || input.length() < 2) {
                System.out.println("Invalid target. Please enter a coordinate such as D10.");
                continue;
            }

            move = parseMove(input);

            if (move == null) {
                System.out.println("Invalid target. Please enter a coordinate such as D10.");
                continue;
            }

            break;
        }

        boolean hit = game.playerShoots(move);


        if (hit) {
            System.out.println("HIT!");
        } else {
            System.out.println("Miss.");
        }
    }

    private Move parseMove(String s) {
        if (s.isEmpty()) {
            return null;
        }

        String lowerCase = s.trim().toLowerCase();
        if (s.length() < 2 || s.length() > 3) {
            return null;
        }

        char row = lowerCase.charAt(0);
        if (row < 'a' || row > 'j') {
            return null;
        }

        String col = lowerCase.substring(1);
        for (int i = 0; i < col.length(); i++) {
            if (!col.matches("^(10|[1-9])$")) return null;
        }

        int colNum = Integer.parseInt(col) - 1;

        int rowNum = row - 'a';

        return new Move(rowNum, colNum);
    }

    int charToNumber(char row) {
        if (row >= 'a' && row <= 'j') {
            return row - 'a';
        } else if (row >= 'A' && row <= 'J') {
            return row - 'A';
        } else {
            return -1;
        }
    }

    private void displayGameEndMessage() {
        displayFogBoard();
        displayOpponentPoints();
//        displayOpponentHits();
        if (game.isPlayerWon()) {
            System.out.println("You win");
        } else {
            System.out.println("I'm sorry, your fort is all wet! They win!");
        }
        System.out.println();
        displayTruthBoard();
        displayOpponentPoints();
        System.out.println("(Lower case fort letters are where you shot.)");
    }

}
