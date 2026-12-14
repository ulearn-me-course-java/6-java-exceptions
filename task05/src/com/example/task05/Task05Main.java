package com.example.task05;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

public class Task05Main {
    public static void main(String[] args) {
        String pathToFile = args[0];

        try {
            String s = readFile(pathToFile);
            System.out.println(s);
        } catch (FileNotFoundException e) {
            System.out.printf("файл \"%s\" не найден\n", pathToFile);
        } catch (IOException e) {
            System.out.printf("произошла ошибка при чтении файла \"%s\"\n", pathToFile);
        }
    }

    /**
     * Считывает содержимое текстового файла построчно в единую строку.
     *
     * @param pathToFile путь к целевому текстовому файлу
     * @return содержимое файла с символами переноса строки {@code \n}
     * @throws FileNotFoundException если файл не существует или недоступен для чтения
     * @throws IOException           если произошла ошибка ввода-вывода при чтении или закрытии потока
     */
    public static String readFile(String pathToFile) throws IOException {
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(pathToFile))) {
            StringBuilder stringBuilder = new StringBuilder();
            String currentLine;
            while ((currentLine = bufferedReader.readLine()) != null) {
                stringBuilder.append(currentLine);
                stringBuilder.append("\n");
            }
            return stringBuilder.toString();
        }
    }
}