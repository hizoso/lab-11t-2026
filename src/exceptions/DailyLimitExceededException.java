package exceptions;

/**
 * Сума зняття перевищує денний ліміт рахунку.
 */
public class DailyLimitExceededException extends AccountException {
    public DailyLimitExceededException(String message) {
        super(message);
    }
}
