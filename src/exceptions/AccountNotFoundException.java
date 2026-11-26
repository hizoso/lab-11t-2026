package exceptions;

/**
 * Рахунок з указаним userId не знайдено.
 */
public class AccountNotFoundException extends AccountException {
    public AccountNotFoundException(String message) {
        super(message);
    }
}
