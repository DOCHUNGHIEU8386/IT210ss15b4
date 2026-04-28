package raia.edu.it210ss15b4.exception;


public class NotFoundProductException extends RuntimeException {
    public NotFoundProductException(String message) {
        super(message);
    }
}