package pillpocket.exception;

public abstract class PillPocketException extends RuntimeException {

    public PillPocketException(String message) {
        super(message);
    }
}