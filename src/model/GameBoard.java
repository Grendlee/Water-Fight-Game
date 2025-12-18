package model;

/*
 * a 10 by 10 game board for the fort battle game
 * */
public class GameBoard {
    private static final int DIMENSION = 10;
    private Spot[][] board;

    public GameBoard() {
        board = new Spot[DIMENSION][DIMENSION];
        for (int i = 0; i < DIMENSION; i++) {
            for (int j = 0; j < DIMENSION; j++) {
                board[i][j] = new Spot(i, j);
            }
        }
    }

    public int getDimension() {
        return DIMENSION;
    }

    public Spot getSpot(int row, int col) {
        if (row < 0 || row >= DIMENSION || col < 0 || col >= DIMENSION) {
            return null;
        }
        return board[row][col];
    }

    public boolean isSpotInBoard(int row, int col) {
        return row >= 0 && row < DIMENSION && col >= 0 && col < DIMENSION;
    }

    public boolean availableSpot(Spot spot) {
        return spot != null && !spot.occupied();
    }


    public boolean availableSpot(int row, int col) {
        Spot spot = getSpot(row, col);
        return availableSpot(spot);
    }

    public void addFortToBoard(Fort fort) {
        for (Spot s : fort.getSpots()) {
            int row = s.getRow();
            int col = s.getCol();
            if (isSpotInBoard(row, col) && availableSpot(row, col)) {
                board[row][col].setOccupyingFor(s.getOccupyingFort());
            }
        }
    }

    public String getPlayerBoard() {
        StringBuilder s = new StringBuilder();
        s.append("       ");
        for (int i = 1; i <= DIMENSION; i++) {
            s.append(i);
            s.append("  ");
        }
        s.append("\n");
        for (int i = 0; i < DIMENSION; i++) {
            s.append("    ");
            s.append((char) ('A' + i));
            s.append("  ");
            for (int col = 0; col < DIMENSION; col++) {
                Spot spot = board[i][col];

                if (!spot.isHit()) {
                    s.append("~  ");
                } else if (spot.occupied()) {
                    s.append("X  ");
                } else {
                    s.append("   ");
                }
            }
            s.append("\n");
        }
        return s.toString();
    }

    public String getTruthBoard() {
        StringBuilder s = new StringBuilder();
        s.append("       ");
        for (int i = 1; i <= DIMENSION; i++) {
            s.append(i);
            s.append("  ");
        }
        s.append("\n");
        for (int i = 0; i < DIMENSION; i++) {
            s.append("    ");
            s.append((char) ('A' + i));
            s.append("  ");
            for (int col = 0; col < DIMENSION; col++) {
                Spot spot = board[i][col];

                if (spot.occupied()) {
                    char fortSymbol = spot.getOccupyingFort();
                    if (spot.isHit()) {
                        s.append(Character.toLowerCase(fortSymbol));
                        s.append("  ");
                    } else {
                        s.append(fortSymbol);
                        s.append("  ");
                    }
                } else {
                    s.append(".  ");
                }
            }
            s.append("\n");
        }
        return s.toString();
    }
}
