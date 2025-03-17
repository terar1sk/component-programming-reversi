package main.java.reversi.core;


public class Board{
    private final int size;
    private Stone[][] board;

    public Board(int size){
        this.size = size;
        board = new Stone[size][size];
        loadBoard();
    }

    public Board(){
        this(8);
    }

    private void loadBoard(){
        for(int a = 0; a < size; a++){
            for(int b = 0; b < size; b++){
                board[a][b] = Stone.EMPTY;
            }
        }
        int mid = size / 2;
        board[mid - 1][mid - 1] = Stone.WHITE;
        board[mid - 1][mid] = Stone.BLACK;
        board[mid][mid - 1] = Stone.BLACK;
        board[mid][mid] = Stone.WHITE;
    }

    public int getSize(){
        return size;
    }

    public Stone[][] getBoard(){
        return board;
    }

    public Stone getStone(int row, int col){
        return board[row][col];
    }

    public void setStone(int row, int col, Stone stone){
        board[row][col] = stone;
    }
}