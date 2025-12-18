package model;

import java.util.ArrayList;
import java.util.List;

/*
 *
 * A fort built from spots, to be used in a game board
 * */
public class Fort {
    private char fortSymbol;
    private List<Spot> spots;
    private int dmgPoints;

    public Fort(char fortSymbol, List<Spot> spots) {
        this.fortSymbol = fortSymbol;
        this.spots = new ArrayList<>(spots);
        for (Spot spot : spots) {
            spot.setOccupyingFor(fortSymbol);
        }
        setDmgPoints();
    }

    public char getFortSymbol() {
        return fortSymbol;
    }

    public List<Spot> getSpots() {
        return new ArrayList<>(spots);
    }

    public boolean isDestroyed() {
        return spots.stream().allMatch(Spot::isHit);
    }

    public int getAliveSpots() {
        return (int) spots.stream().filter(spot -> !spot.isHit()).count();
    }

    public void setDmgPoints() {
        int aliveSpots = getAliveSpots();
        switch (aliveSpots) {
            case 0:
                dmgPoints = 0;
                break;
            case 1:
                dmgPoints = 1;
                break;
            case 2:
                dmgPoints = 2;
                break;
            case 3:
                dmgPoints = 5;
                break;
            case 4:
                dmgPoints = 20;
                break;
            case 5:
                dmgPoints = 20;
                break;
        }
    }

    public void takeDamage(Spot spot) {
        if (spots.contains(spot)) {
            setDmgPoints();
        }
    }

    public int getDamagePoints() {
        return dmgPoints;
    }
}
