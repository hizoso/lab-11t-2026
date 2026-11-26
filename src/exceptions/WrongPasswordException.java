package exceptions;

/**
 * Введено неправильний пароль до рахунку.
 */
public class WrongPasswordException extends AccountException {
    public WrongPasswordException(String message) {
        super(message);
    }
}
