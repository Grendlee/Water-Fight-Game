package model;

/*
 * Represents a spot on tha game board of rows and cols.
 * Has a state to represent if the spot is occupied by a fort and hit by the player
 * */
public class Spot {
    private int row;
    private int col;
    private boolean hit;
    private char occupyingFort;

    public Spot(int row, int col) {
        this.row = row;
        this.col = col;
        this.hit = false;
        this.occupyingFort = '0';
    }

    public Spot(int row, int col, char occupyingFort) {
        this.row = row;
        this.col = col;
        this.hit = false;
        this.occupyingFort = occupyingFort;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }

    public boolean isHit() {
        return hit;
    }

    public void setHit(boolean hit) {
        this.hit = hit;
    }

    public char getOccupyingFort() {
        return occupyingFort;
    }

    public void setOccupyingFor(char occupyingFort) {
        this.occupyingFort = occupyingFort;
    }

    public boolean occupied() {
        return occupyingFort != '0';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Spot spot = (Spot) obj;

        return row == spot.row && col == spot.col;
    }
}
