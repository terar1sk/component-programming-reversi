package main.java.reversi;

import main.java.reversi.core.Game;
import main.java.reversi.ui.ConsoleUI;

public class Main{
    public static void main(String[] args){
        Game game = new Game();
        ConsoleUI ui = new ConsoleUI(game);
        ui.start();
    }
}