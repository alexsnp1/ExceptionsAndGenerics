package Exceptions.task_2;

public class UncheckedExceptionExample {
    //Напишите метод, который принимает на вход два числа и выполняет их деление.
    //Обработайте ситуацию, когда второе число равно нулю, чтобы избежать исключения при делении.
    public static void main(String[] args) {
        divideNumber(5,2);
        divideNumber(5,0);
    }

    public static void divideNumber(int a, int b) {
        try {
            System.out.println(a / b);
        } catch (ArithmeticException e) {
            System.out.println("You can't divide by 0");
        }
    }
}
