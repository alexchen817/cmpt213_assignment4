import model.GameBoardManager;
import view.TextUI;

public class Main {
    public static void main(String[] args) {
        GameBoardManager manager = new GameBoardManager();
        TextUI ui = new TextUI(manager, manager.getStats());
        ui.startGame();
    }
}
