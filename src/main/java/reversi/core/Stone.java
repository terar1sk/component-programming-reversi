package main.java.reversi.core;


public enum Stone{
    EMPTY, BLACK, WHITE;

    public Stone front(){
        if(this == BLACK){
            return WHITE;
        }
        if(this == WHITE){
            return BLACK;
        }
        return EMPTY;
    }
}