package com.example.task04;

/**
 * Пользовательское исключение, выбрасываемое при передаче некорректного аргумента.
 * Наследуется от {@link IllegalArgumentException}, поэтому является непроверяемым (unchecked).
 */
public class MyException extends IllegalArgumentException {

    private static final long serialVersionUID = 1L;

    /**
     * Создает исключение без детального сообщения об ошибке.
     */
    public MyException() {
        super();
    }

    /**
     * Создает исключение с указанным детальным сообщением об ошибке.
     *
     * @param message детальное сообщение об ошибке
     */
    public MyException(String message) {
        super(message);
    }

    /**
     * Создает исключение с указанным детальным сообщением и первопричиной (цепочка исключений).
     *
     * @param message детальное сообщение об ошибке
     * @param cause   исходное исключение, ставшее причиной текущего
     */
    public MyException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Создает исключение на основе первопричины.
     *
     * @param cause исходное исключение, ставшее причиной текущего
     */
    public MyException(Throwable cause) {
        super(cause);
    }
}