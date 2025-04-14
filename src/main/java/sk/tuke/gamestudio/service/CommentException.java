package sk.tuke.gamestudio.service;

public class CommentException extends RuntimeException{
    public CommentException(String message, Throwable cause){
        super(message, cause);
    }
    public CommentException(Throwable cause){
        super(cause);
    }
}