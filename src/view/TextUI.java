package view;

import model.GameBoard;
import model.GameBoardManager;

public class TextUI {
    GameBoardManager manager;
    TextUIHelper UIhelper;

    public TextUI() {
        manager = new GameBoardManager();
        UIhelper = new TextUIHelper();
    }

    public void startGame() {
        printWelcome();
        printBoard();
        getMove();

    }

    private void getMove() {
        System.out.print("Enter a sum: ");
        String move = UIhelper.getMove();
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
            if (i % 3 == 0) {
                System.out.println();
            }
            System.out.printf("%-10d", board.getCell(i).getValue());
        }
        // spacing
        System.out.println();
    }
}
