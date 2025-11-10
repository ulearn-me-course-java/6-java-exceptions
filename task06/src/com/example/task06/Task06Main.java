package com.example.task06;

public class Task06Main {
    public static void main(String[] args) {
        //здесь вы можете вручную протестировать ваше решение, вызывая реализуемый метод и смотря результат
        // например вот так:

        new Task06Main().printMethodName();

    }

    void printMethodName() {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();// Получаем стек вызовов текущего потока

        System.out.print(stackTrace[2].getMethodName());// stackTrace[2] — метод, который вызвал printMethodName
    }

}