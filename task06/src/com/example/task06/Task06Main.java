package com.example.task06;

public class Task06Main {
    public static void main(String[] args) {
        //здесь вы можете вручную протестировать ваше решение, вызывая реализуемый метод и смотря результат
        // например вот так:
        /*
        new Task06Main().printMethodName();
         */
    }

    void printMethodName() {
        // Получаем стек вызовов
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();

        // Элемент с индексом 2 содержит информацию о методе, который вызвал текущий метод
        // Индекс 0: getStackTrace
        // Индекс 1: текущий метод (printMethodName)
        // Индекс 2: метод, который вызвал printMethodName
        String callerMethodName = stackTrace[2].getMethodName();

        System.out.print(callerMethodName);
    }
}