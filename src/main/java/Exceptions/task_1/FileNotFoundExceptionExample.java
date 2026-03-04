package Exceptions.task_1;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class FileNotFoundExceptionExample {
    //Напишите программу, которая пытается открыть файл с именем "data.txt".
    // Если файл не найден, программа должна обработать исключение и вывести сообщение:
    // "Файл не найден".
    public static void main(String[] args) {
        try {
            new FileReader("data.txt");
        } catch (FileNotFoundException e) {
            System.out.println("File not found");
        }
    }
}
