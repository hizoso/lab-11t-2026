package exceptions;

/**
 * Недостатньо коштів: баланс рахунку не може стати від'ємним.
 */
public class InsufficientFundsException extends AccountException {
    public InsufficientFundsException(String message) {
        super(message);
    }
}
