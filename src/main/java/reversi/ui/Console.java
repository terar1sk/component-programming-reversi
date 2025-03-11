package main.java.reversi.ui;

import main.java.reversi.core.Game;
import main.java.reversi.core.Move;
import main.java.reversi.core.Stone;
import main.java.reversi.service.Hint;
import java.util.Scanner;
import java.util.List;


public class Console{
    private Game game;
    private Scanner scanner;
    private Hint hint;

    public Console(Game game){
        this.game = game;
        scanner = new Scanner(System.in);
        hint = new Hint(game);
    }

    public void start(){
        while(!game.isGameOver()){
            printBoard();
            System.out.println("Turn: " + game.getCurStone());
            List<Move> valid = game.getValid(game.getCurStone());
            if(valid.isEmpty()){
                System.out.println("No available moves for " + game.getCurStone());
                if(!game.hasValid(game.getCurStone().front())){
                    break;
                }
                game.Move(-1, -1, game.getCurStone());
                continue;
            }
            System.out.println("Enter move 'format: row col' or 'hint' for a tip:");
            String input = scanner.nextLine();
            if(input.equalsIgnoreCase("hint")){
                List<Move> hints = hint.getHints(game.getCurStone());
                System.out.print("Hints: ");
                for(Move move : hints){
                    System.out.print("(" + move.getRow() + ", " + move.getCol() + ") ");
                }
                System.out.println();
                continue;
            }
            String[] part = input.split(" ");
            if(part.length != 2){
                System.out.println("Invalid input format.");
                continue;
            }
            try{
                int row = Integer.parseInt(part[0]);
                int col = Integer.parseInt(part[1]);
                if(!game.Move(row, col, game.getCurStone())){
                    System.out.println("Invalid move. Please try again.");
                }
            }
            catch(NumberFormatException ex){
                System.out.println("Invalid input format.");
            }
        }
        printBoard();
        int black = game.countStones(Stone.BLACK);
        int white = game.countStones(Stone.WHITE);
        System.out.println("Game over!");
        System.out.println("Black: " + black + "  White: " + white);
        if(black > white){
            System.out.println("Black wins!");
        }
        else if(white > black){
            System.out.println("White wins!");
        }
        else{
            System.out.println("Draw!");
        }
    }

    private void printBoard(){
        System.out.println("  0 1 2 3 4 5 6 7");
        for(int a = 0; a < game.getBoard().getSize(); a++){
            System.out.print(a + " ");
            for(int b = 0; b < game.getBoard().getSize(); b++){
                Stone stone = game.getBoard().getStone(a, b);
                switch(stone){
                    case WHITE:
                        System.out.print("W ");
                        break;
                    case BLACK:
                        System.out.print("B ");
                        break;
                    default:
                        System.out.print("- ");
                        break;
                }
            }
            System.out.println();
        }
    }
}