package exceptions;

/**
 * Сума внеску або зняття повинна бути більшою за 0.
 */
public class InvalidAmountException extends AccountException {
    public InvalidAmountException(String message) {
        super(message);
    }
}
