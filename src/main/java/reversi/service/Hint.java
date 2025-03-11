package main.java.reversi.service;

import main.java.reversi.core.Game;
import main.java.reversi.core.Move;
import main.java.reversi.core.Stone;
import java.util.List;


public class Hint{
    private Game game;

    public Hint(Game game){
        this.game = game;
    }

    public List<Move> getHints(Stone player){
        return game.getValid(player);
    }
}