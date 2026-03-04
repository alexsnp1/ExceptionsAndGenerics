package Exceptions.task_4;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MyOwnUncheckedExceptionExample {
    //Напишите функцию, которая принимает строку в качестве аргумента и проверяет
    //, является ли строка правильным электронным адресом.
    //Если строка не удовлетворяет критериям, функция должна выбрасывать непроверяемое исключение.

    public static void main(String[] args) {
//        checkIfEmailCorrect("te1stmail.com");
        checkIfEmailCorrect("te1@stmail.com");
    }
    public static void checkIfEmailCorrect(String email) {
        String regex = "^[A-Za-z0-9+_.-]+@(.+)$";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(email);
        if (!matcher.matches()) {
            throw new InvalidEmailException("Invalid email");
        }
    }
}
