package main.java.reversi.core;


public class Board{
    private final int SIZE = 8;
    private Stone[][] board;

    public Board(){
        board = new Stone[SIZE][SIZE];
        loadBoard();
    }

    private void loadBoard(){
        for(int a = 0; a < SIZE; a++){
            for(int b = 0; b < SIZE; b++){
                board[a][b] = Stone.EMPTY;
            }
        }
        board[3][3] = Stone.WHITE;
        board[3][4] = Stone.BLACK;
        board[4][3] = Stone.BLACK;
        board[4][4] = Stone.WHITE;
    }

    public int getSize(){
        return SIZE;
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