package com.example.task07;

public class Task07Main {

    public static final String CHECKED = "checked";
    public static final String UNCHECKED = "unchecked";
    public static final String NONE = "none";

    public static void main(String[] args) {
        Task07Main main = new Task07Main();
        main.processor = new Processor() {
            @Override
            public Object process() throws Exception {
                throw new RuntimeException("непроверяемое");
            }

        };
        System.out.println(main.getExceptionType());
    }

    public Processor processor;

    public String getExceptionType() {
        //todo напишите здесь свою корректную реализацию этого метода, вместо существующей
        try {
            processor.process(); //todo вы можете заменить реализацию этого метода для ручного дебага
        } catch (RuntimeException e) {
            return UNCHECKED;
        } catch (Exception e) {
            return CHECKED;
        }
        return NONE;
    }

}