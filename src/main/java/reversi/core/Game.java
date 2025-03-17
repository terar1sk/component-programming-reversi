package main.java.reversi.core;

import java.util.ArrayList;
import java.util.List;


public class Game{
    private Board board;
    private Stone nowStone;
    private boolean gameOver;

    public Game(int boardSize){
        board = new Board(boardSize);
        nowStone = Stone.BLACK;
        gameOver = false;
    }

    public Game(){
        this(8);
    }

    public Board getBoard(){
        return board;
    }

    public Stone getCurStone(){
        return nowStone;
    }

    public boolean isGameOver(){
        return gameOver;
    }

    public boolean Move(int row, int col, Stone stone){
        if(row == -1 && col == -1){
            if(hasValid(stone.front())){
                nowStone = stone.front();
            }
            else{
                gameOver = true;
            }
            return true;
        }
        if(!isValid(row, col, stone)){
            return false;
        }
        board.setStone(row, col, stone);
        flipStones(row, col, stone);
        if(hasValid(stone.front())){
            nowStone = stone.front();
        }
        else if(!hasValid(stone)){
            gameOver = true;
        }
        return true;
    }

    public boolean hasValid(Stone stone){
        for(int a = 0; a < board.getSize(); a++){
            for(int b = 0; b < board.getSize(); b++){
                if(isValid(a, b, stone)){
                    return true;
                }
            }
        }
        return false;
    }

    public boolean isValid(int row, int col, Stone stone){
        if(row < 0 || row >= board.getSize() || col < 0 || col >= board.getSize()){
            return false;
        }
        if(board.getStone(row, col) != Stone.EMPTY){
            return false;
        }
        int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};
        Stone enemyStone = stone.front();
        for(int way = 0; way < 8; way++){
            int x = row + dx[way];
            int y = col + dy[way];
            boolean hasEnemyBetween = false;
            while(x >= 0 && x < board.getSize() && y >= 0 && y < board.getSize()){
                if(board.getStone(x, y) == enemyStone){
                    hasEnemyBetween = true;
                }
                else if(board.getStone(x, y) == stone){
                    if(hasEnemyBetween){
                        return true;
                    }
                    else{
                        break;
                    }
                }
                else{
                    break;
                }
                x += dx[way];
                y += dy[way];
            }
        }
        return false;
    }

    public List<Move> getValid(Stone stone){
        List<Move> moves = new ArrayList<>();
        for(int a = 0; a < board.getSize(); a++){
            for(int b = 0; b < board.getSize(); b++){
                if(isValid(a, b, stone)){
                    moves.add(new Move(a, b));
                }
            }
        }
        return moves;
    }

    public int countStones(Stone stone){
        int cnt = 0;
        for(int a = 0; a < board.getSize(); a++){
            for(int b = 0; b < board.getSize(); b++){
                if(board.getStone(a, b) == stone){
                    cnt++;
                }
            }
        }
        return cnt;
    }

    private void flipStones(int row, int col, Stone stone){
        int[] dx = {-1, -1, -1, 0, 0, 1, 1, 1};
        int[] dy = {-1, 0, 1, -1, 1, -1, 0, 1};
        Stone enemyStone = stone.front();
        for(int way = 0; way < 8; way++){
            int x = row + dx[way];
            int y = col + dy[way];
            ArrayList<Move> stoneFlip = new ArrayList<>();
            while(x >= 0 && x < board.getSize() && y >= 0 && y < board.getSize()){
                Stone current = board.getStone(x, y);
                if(current == enemyStone){
                    stoneFlip.add(new Move(x, y));
                }
                else if(current == stone){
                    if(!stoneFlip.isEmpty()){
                        for(Move move : stoneFlip){
                            board.setStone(move.getRow(), move.getCol(), stone);
                        }
                    }
                    break;
                }
                else{
                    break;
                }
                x += dx[way];
                y += dy[way];
            }
        }
    }
}