package view;

import model.GameBoard;
import model.GameBoardManager;

import javax.swing.*;

public class TextUI {
    TextUIHelper inputHelper;
    GameBoardManager manager;

    public TextUI() {
        inputHelper = new TextUIHelper();
        manager = new GameBoardManager();
    }

    public void startGame() {
        printWelcome();
        printBoard();
    }

    private void printWelcome() {
        System.out.println("------------------------\n" +
                "Welcome to Sum-Awesome Game!\n" +
                "by Alex Chen and Daniel Shi\n" +
                "------------------------");
    }

    private void printBoard() {
        GameBoard board = manager.getBoard();

        for (int i = 0; i < board.getSize(); i++) {
            System.out.print(board.getCell(i).getValue() + "  ");
        }
    }
}
