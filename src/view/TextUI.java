package view;

import org.w3c.dom.Text;

import javax.swing.*;

public class TextUI {
    TextUIHelper inputHelper;

    public TextUI() {
        inputHelper = new TextUIHelper();
    }

    public void startGame() {
        printWelcome();
        while (true) {
            String input = inputHelper.getInput();
        }
    }

    private void printWelcome() {
        System.out.println("------------------------\n" +
                "Welcome to Sum-Awesome Game!\n" +
                "by Alex Chen and Daniel Shi\n" +
                "------------------------");
    }
}
