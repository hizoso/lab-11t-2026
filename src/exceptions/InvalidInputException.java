package exceptions;

/**
 * Користувач ввів дані в некоректному форматі (наприклад, текст замість числа).
 */
public class InvalidInputException extends AccountException {
    public InvalidInputException(String message) {
        super(message);
    }
}
