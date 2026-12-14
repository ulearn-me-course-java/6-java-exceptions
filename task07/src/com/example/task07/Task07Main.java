package com.example.task07;

import java.util.Objects;

public class Task07Main {

    public static final String CHECKED = "checked";
    public static final String UNCHECKED = "unchecked";
    public static final String NONE = "none";

    public Processor processor;

    public static void main(String[] args) {
    }

    public String getExceptionType() {
        Objects.requireNonNull(processor, "processor must not be null");

        try {
            processor.process();
            return NONE;
        } catch (RuntimeException | Error e) {
            return UNCHECKED;
        } catch (Exception e) {
            return CHECKED;
        }
    }
}