package sk.tuke.gamestudio.service;

public class RatingException extends RuntimeException{
    public RatingException(String message, Throwable cause){
        super(message, cause);
    }
    public RatingException(Throwable cause){
        super(cause);
    }
}