package Exceptions.task_3;

public class MyOwnCheckedExceptionExample {
    // Разработайте метод, который проверяет валидность возраста пользователя.
    // Если возраст меньше 0 или больше 150, метод должен выбрасывать проверяемое исключение.
    public static void main(String[] args) {
        try {
            checkIfAgeIsValid(5);
            checkIfAgeIsValid(200);
        } catch (InvalidAgeException e) {
            System.out.println(e.getMessage());
        }
    }
    public static void checkIfAgeIsValid(int age) throws InvalidAgeException{
        if (age < 0 || age > 150) {
            throw new InvalidAgeException("Invalid user age");
        }
    }
}
