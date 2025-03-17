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
        String pink = "\033[38;5;213m";
        String green = "\033[38;5;120m";
        String red = "\033[38;5;203m";
        String reset = "\033[0m";

        while(!game.isGameOver()){
            printBoard();
            System.out.println(pink + "Turn: " + reset + green +game.getCurStone() + reset);
            List<Move> valid = game.getValid(game.getCurStone());
            if(valid.isEmpty()){
                System.out.println(red + "No available moves for " + reset + green + game.getCurStone() + reset);
                if(!game.hasValid(game.getCurStone().front())){
                    break;
                }
                game.Move(-1, -1, game.getCurStone());
                continue;
            }
            System.out.println(pink + "Enter move " + reset + green + "'format: row col'" + reset + pink + " or " + reset + green + "'hint'" + reset + pink + " for a tip or " + reset + green + "'-1 -1' " + reset + pink + "for a skip turn:" + reset);
            String input = scanner.nextLine();
            if(input.equalsIgnoreCase("hint")){
                List<Move> hints = hint.getHints(game.getCurStone());
                System.out.print(pink + "Hints: " + reset);
                for(Move move : hints){
                    System.out.print(green + "(" + move.getRow() + ", " + move.getCol() + ") " + reset);
                }
                System.out.println();
                continue;
            }
            String[] part = input.split(" ");
            if(part.length != 2){
                System.out.println(red + "Invalid input format." + reset);
                continue;
            }
            try{
                int row = Integer.parseInt(part[0]);
                int col = Integer.parseInt(part[1]);
                if(!game.Move(row, col, game.getCurStone())){
                    System.out.println(red + "Invalid move. Please try again." + reset);
                }
            }
            catch(NumberFormatException ex){
                System.out.println(red + "Invalid input format." + reset);
            }
        }
        printBoard();
        int black = game.countStones(Stone.BLACK);
        int white = game.countStones(Stone.WHITE);
        System.out.println(green + "Game over!" + reset);
        System.out.println(green + "Black: " + reset + black + green +"  White: " + reset + white);
        if(black > white){
            System.out.println(green + "Black wins!" + reset);
        }
        else if(white > black){
            System.out.println(green + "White wins!" + reset);
        }
        else{
            System.out.println(green + "Draw!" + reset);
        }
    }

    private void printBoard(){
        String black1 = "\033[38;5;242m";
        String whiteb1 = "\033[38;5;231m";
        String darkyellow = "\033[38;5;179m";
        String lightyellow = "\033[38;5;229m";
        String reset = "\033[0m";

        System.out.print(darkyellow + "  ");
        for(int a = 0; a < game.getBoard().getSize(); a++){
            System.out.print(a + " ");
        }
        System.out.println(reset);
        for(int a = 0; a < game.getBoard().getSize(); a++){
            System.out.print(darkyellow + a + " " + reset);
            for(int b = 0; b < game.getBoard().getSize(); b++){
                Stone stone = game.getBoard().getStone(a, b);
                switch(stone){
                    case WHITE:
                        System.out.print(whiteb1 + "W " + reset);
                        break;
                    case BLACK:
                        System.out.print(black1 + "B " + reset);
                        break;
                    default:
                        System.out.print(lightyellow + "- " + reset);
                        break;
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args){
        String color1 = "\033[38;5;231m";
        String color2 = "\033[38;5;225m";
        String color3 = "\033[38;5;219m";
        String color4 = "\033[38;5;213m";
        String color5 = "\033[38;5;207m";
        String color6 = "\033[38;5;201m";
        String color7 = "\033[38;5;129m";
        String reset = "\033[0m";

        System.out.println(color1 + "██████╗  ███████╗ ██╗   ██╗ ███████╗ ██████╗  ███████╗ ██╗" + reset);
        System.out.println(color2 + "██╔══██╗ ██╔════╝ ██║   ██║ ██╔════╝ ██╔══██╗ ██╔════╝ ██║" + reset);
        System.out.println(color3 + "██████╔╝ █████╗   ██║   ██║ █████╗   ██████╔╝ ███████╗ ██║" + reset);
        System.out.println(color4 + "██╔══██╗ ██╔══╝   ╚██╗ ██╔╝ ██╔══╝   ██╔══██╗ ╚════██║ ██║" + reset);
        System.out.println(color5 + "██║  ██║ ███████╗  ╚████╔╝  ███████╗ ██║  ██║ ███████║ ██║" + reset);
        System.out.println(color6 + "╚═╝  ╚═╝ ╚══════╝   ╚═══╝   ╚══════╝ ╚═╝  ╚═╝ ╚══════╝ ╚═╝" + reset);
        System.out.println(color7 + "                by " + reset + color4 + "Dmytro Isai" + reset + color7 + " (˃ᆺ˂✿)                " + reset);
        System.out.println();

        Scanner scanner = new Scanner(System.in);
        System.out.println(color4 + "Enter board size (even number 8, 10, 12, ...):" + reset);
        int size = 8;
        try{
            size = Integer.parseInt(scanner.nextLine());
            if(size % 2 != 0 || size < 4){
                System.out.println(color4 + "Board size must be even and at least 4. Using default size 8." + reset);
                size = 8;
            }
        }catch(NumberFormatException ex){
            System.out.println(color4 + "Invalid input. Using default board size 8." + reset);
        }
        Game game = new Game(size);
        Console console = new Console(game);
        console.start();
    }
}