package sk.tuke.gamestudio.service;

public class GameStudioException extends RuntimeException{
    public GameStudioException(String message, Throwable cause){
        super(message, cause);
    }

    public GameStudioException(Throwable cause){
        super(cause);
    }
}
