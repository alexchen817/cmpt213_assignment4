package model;

import javax.swing.*;

public class GameBoardManager {
    // NOTE: notify observers when events happen
    // methods should contain the player move, opponents moves, attacks, fills, etc

    private GameBoard gameBoard;
    private int strength;

    public GameBoardManager() {
        gameBoard = new GameBoard();
        this.strength = 0;
    }

    public GameBoard getBoard() {
        return this.gameBoard;
    }

    public int getStrength() {
        return strength;
    }

    public void addStrength(int strength) {
        this.strength += strength;
    }
}
