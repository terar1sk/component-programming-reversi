package main.java.reversi;

import main.java.reversi.core.Game;
import main.java.reversi.ui.Console;

public class Main{
    public static void main(String[] args){
        Game game = new Game();
        Console ui = new Console(game);
        ui.start();
    }
}