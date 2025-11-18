package view;

import java.util.Scanner;

public class TextUIHelper {

    private Scanner scanner;

    public TextUIHelper() {
        scanner = new Scanner(System.in);
    }
    public String getMove() {
        return scanner.nextLine();
    }
}
