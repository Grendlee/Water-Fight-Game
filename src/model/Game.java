package model;


import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/*
 * Main game engine for fort battle that generates forts randomly by brute force
 * */
public class Game {
    private static final int FORT_CAPACITY = 5;
    private static final int HEALTH = 2500;
    private int opponentScore = 0;
    private GameBoard board;
    private List<Fort> forts;
    private boolean gameOver;
    private boolean playerWon;
    private Random random;

    public Game(int numOpponents) {
        this.board = new GameBoard();
        this.forts = new ArrayList<>();
        this.gameOver = false;
        this.playerWon = false;
        this.random = new Random();
        generateForts(numOpponents);
    }

    private void generateForts(int numOpponents) {
        int fortsBuilt = 0;
        int maxIterations = 1000;
        int iteration = 0;
        while ((fortsBuilt < numOpponents) && (iteration < maxIterations)) {
            if (attemptBuildFort((char) ('A' + fortsBuilt))) {
                fortsBuilt += 1;
            }
            iteration += 1;
        }
        if (fortsBuilt < numOpponents) {
            throw new IllegalStateException("Error: Unable to place " + numOpponents + " on the board.\n"
                    + "Try running game again with fewer forts.");
        }
    }

    private boolean attemptBuildFort(char fortSymbol) {
        int startRow = random.nextInt(board.getDimension());
        int startCol = random.nextInt(board.getDimension());

        Spot proposedStart = board.getSpot(startRow, startCol);

        if (!board.availableSpot(proposedStart)) {
            return false;
        }

        List<Spot> builtSpots = new ArrayList<Spot>();
        builtSpots.add(proposedStart);

        int[][] moves = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
        int attempts = 0;

        while (builtSpots.size() < FORT_CAPACITY && attempts < 1000) {
            attempts += 1;
            Spot randomBuilt = builtSpots.get(random.nextInt(builtSpots.size()));
            int randMove = random.nextInt(moves.length);
            int proposedRow = randomBuilt.getRow() + moves[randMove][0];
            int proposedCol = randomBuilt.getCol() + moves[randMove][1];
            if (board.isSpotInBoard(proposedRow, proposedCol) &&
                    board.availableSpot(proposedRow, proposedCol)) {
                Spot spot = board.getSpot(proposedRow, proposedCol);

                if (!builtSpots.contains(spot)) {
                    builtSpots.add(spot);
                }
            }
            if (builtSpots.size() >= FORT_CAPACITY) {
                break;
            }
        }
        if (builtSpots.size() < FORT_CAPACITY) {
            return false;
        }
        Fort fort = new Fort(fortSymbol, builtSpots);
        board.addFortToBoard(fort);
        forts.add(fort);
        return true;
    }


    public boolean playerShoots(Move move) {
        int row = move.getRow();
        int col = move.getCol();
        Spot spotToShoot = board.getSpot(row, col);
        if (spotToShoot == null) {
            return false;
        }
        spotToShoot.setHit(true);
        if (spotToShoot.occupied()) {
            forts.stream()
                    .filter(f -> f.getSpots().contains(spotToShoot))
                    .forEach(f -> f.takeDamage(spotToShoot));
            checkGameOver();
            return true;
        }
        return false;
    }

    private void checkGameOver() {
        if (!forts.isEmpty() && forts.stream().allMatch(f -> f.isDestroyed())) {
            gameOver = true;
            playerWon = true;
            return;
        }
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public void setGameOver(boolean gameOver) {
        this.gameOver = gameOver;
    }

    public boolean isPlayerWon() {
        return playerWon;
    }

    public GameBoard getBoard() {
        return board;
    }

    public List<Fort> getOpponentForts() {
        return new ArrayList<>(forts);
    }

    public int getOpponentScore() {
        return opponentScore;
    }

    public void opponentsShoot() {
        int dmgTaken = forts.stream()
                .filter(f -> !f.isDestroyed())
                .mapToInt(fort -> {
                    fort.setDmgPoints();
                    return fort.getDamagePoints();
                })
                .sum();
        opponentScore += dmgTaken;
        if (getOpponentScore() >= HEALTH) {
            gameOver = true;
            playerWon = false;
        }
    }
}
