package com.example.task06;

public class Task06Main {
    public static void main(String[] args) {
        Task06Main task = new Task06Main();
        task.printMethodName();
    }

    /**
     * Определяет имя метода, вызвавшего текущий метод, и выводит его в консоль.
     * При вызове без вызывающего фрейма выводит {@code "unknown"}.
     */
    void printMethodName() {
        Exception e = new Exception();

        StackTraceElement[] stackTrace = e.getStackTrace(); //[printMethodName, main]
        String callerMethodName = stackTrace.length > 1
                ? stackTrace[1].getMethodName()
                : "unknown";
        System.out.printf("%s\n", callerMethodName);
    }
}